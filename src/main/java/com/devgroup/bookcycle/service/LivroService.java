package com.devgroup.bookcycle.service;

import com.devgroup.bookcycle.dto.livroDTO.livroRequest.GeneroDTO;
import com.devgroup.bookcycle.dto.livroDTO.brasilApi.BrasilApiResponse;
import com.devgroup.bookcycle.dto.livroDTO.brasilApi.LivroResponse;
import com.devgroup.bookcycle.dto.livroDTO.livroRequest.IdDTO;
import com.devgroup.bookcycle.dto.livroDTO.livroRequest.LivroRequest;
import com.devgroup.bookcycle.dto.livroDTO.livroRequest.TituloDTO;
import com.devgroup.bookcycle.dto.livroDTO.livroResponse.LivroListagemDTO;
import com.devgroup.bookcycle.dto.usuarioDTO.usuarioRequest.IdUsuarioRequest;
import com.devgroup.bookcycle.model.books.ImagensModel;
import com.devgroup.bookcycle.model.books.LivroModel;
import com.devgroup.bookcycle.model.books.favoritos.Favorito;
import com.devgroup.bookcycle.model.books.favoritos.FavoritoId;
import com.devgroup.bookcycle.model.users.UsuarioModel;
import com.devgroup.bookcycle.repository.book.FavoritoRepository;
import com.devgroup.bookcycle.repository.book.LivroRepository;
import com.devgroup.bookcycle.repository.users.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

@Service

public class LivroService {
    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CloudinaryService cloudinaryService;

    @Autowired
    private FavoritoRepository favoritoRepository;

    @Transactional
    public LivroModel salvarLivroComImagens(LivroModel livroModel, Integer idUsuario, List<MultipartFile> arquivoImagens) throws IOException {

        // 1. Busca o usuário no banco de dados
        UsuarioModel usuarioExistente = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com o ID: " + idUsuario));

        // 2. Associa o usuário ao livro
        livroModel.setUsuario_model(usuarioExistente);

        // 3. Inicializa e processa as imagens
        if (livroModel.getImagem() == null) {
            livroModel.setImagem(new ArrayList<>());
        }

        if (arquivoImagens != null && !arquivoImagens.isEmpty()) {
            for (MultipartFile arquivo : arquivoImagens) {
                if (!arquivo.isEmpty()) {
                    String urlGerada = cloudinaryService.uploadFile(arquivo);
                    ImagensModel novaImagem = new ImagensModel();
                    novaImagem.setImagem(urlGerada);
                    novaImagem.setLivro_model(livroModel);

                    livroModel.getImagem().add(novaImagem);
                }
            }
        }
        // 4. Salva o livro
        return livroRepository.save(livroModel);
    }
    //----------------------------------------------------------------------------------------------------------------------
    //----------------------------------------------------------------------------------------------------------------------
    public LivroResponse pesquisaIsbn(LivroRequest request) {
        // 1. Remove qualquer caractere que não seja número
        String isbnLimpo = request.getIsbn().replaceAll("\\D", "");

        // 2. URL da Brasil API para consulta de ISBN
        String url = "https://brasilapi.com.br/api/isbn/v1/" + isbnLimpo;

        RestTemplate restTemplate = new RestTemplate();

        try {
            // 3. Faz a requisição mapeando para o DTO da Brasil API
            BrasilApiResponse apiResponse = restTemplate.getForObject(url, BrasilApiResponse.class);

            if (apiResponse == null || apiResponse.getTitle() == null) {
                throw new RuntimeException("Livro não encontrado para o ISBN informado.");
            }

            // 4. Instancia e popula o LivroResponseDTO com os dados recebidos
            LivroResponse responseDTO = new LivroResponse();
            responseDTO.setIsbn(apiResponse.getIsbn());
            responseDTO.setTitulo(apiResponse.getTitle());
            responseDTO.setEditora(apiResponse.getPublisher());
            responseDTO.setAno(apiResponse.getYear());
            responseDTO.setSinopse(apiResponse.getSynopsis());


            // Formata a lista de autores para uma única String separada por vírgula
            if (apiResponse.getAuthors() != null && !apiResponse.getAuthors().isEmpty()) {
                responseDTO.setAutor(String.join(", ", apiResponse.getAuthors()));
            } else {
                responseDTO.setAutor("Autor Desconhecido");
            }
            if(apiResponse.getSubjects() != null && !apiResponse.getSubjects().isEmpty()) {
                responseDTO.setGeneros(String.join(", ", apiResponse.getSubjects()));
            } else {
                responseDTO.setGeneros("Gênero Desconhecido");
            }

            // 5. Retorna o DTO pronto para o Controller
            return responseDTO;

        } catch (HttpClientErrorException.NotFound e) {
            // A Brasil API retorna 404 quando o livro não é encontrado
            throw new RuntimeException("Livro não encontrado para o ISBN informado na Brasil API.");
        } catch (Exception e) {
            throw new RuntimeException("Erro ao consultar a Brasil API: " + e.getMessage());
        }
    }
    //----------------------------------------------------------------------------------------------------------------------
    //----------------------------------------------------------------------------------------------------------------------
    @Transactional
    public List<LivroListagemDTO> buscarTodosLivros() {
        List<LivroModel> livros = livroRepository.findAllComImagens();

        return livros.stream().map(livro -> {
            // Agora é uma lista de Strings
            List<String> imagensUrls = new ArrayList<>();

            if (livro.getImagem() != null && !livro.getImagem().isEmpty()) {
                // Converte a lista de objetos de imagem para uma lista apenas com as URLs (Strings)
                imagensUrls = livro.getImagem().stream()
                        .map(img -> img.getImagem())
                        .collect(toList());
            }


            return new LivroListagemDTO(
                    livro.getId_livro(),
                    livro.getUsuario_model().getId_usuario(),
                    livro.getUsuario_model().getNome_usuario(),
                    livro.getUsuario_model().getImagem_perfil(),
                    livro.getUsuario_model().getEmail(),
                    livro.getTitulo(),
                    livro.getPreco(),
                    livro.getGenero(),
                    livro.getDescricao(),
                    livro.getAutor(),
                    livro.getTipo(),
                    imagensUrls
            );
        }).collect(toList());
    }
    //----------------------------------------------------------------------------------------------------------------------
    //----------------------------------------------------------------------------------------------------------------------

    public List<LivroListagemDTO> pesquisaGenero(GeneroDTO genero) {

        List<LivroModel> livros = livroRepository.findByGenero(genero.genero());

        if (livros.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,"Nenhum livro encontrado para o gênero informado.");
        }
        return livros.stream().map(livro -> {
            // Agora é uma lista de Strings
            List<String> imagensUrls = new ArrayList<>();

            if (livro.getImagem() != null && !livro.getImagem().isEmpty()) {
                // Converte a lista de objetos de imagem para uma lista apenas com as URLs (Strings)
                imagensUrls = livro.getImagem().stream()
                        .map(img -> img.getImagem())
                        .collect(toList());
            }


            return new LivroListagemDTO(
                    livro.getId_livro(),
                    livro.getUsuario_model().getId_usuario(),
                    livro.getUsuario_model().getNome_usuario(),
                    livro.getUsuario_model().getImagem_perfil(),
                    livro.getUsuario_model().getEmail(),
                    livro.getTitulo(),
                    livro.getPreco(),
                    livro.getGenero(),
                    livro.getDescricao(),
                    livro.getAutor(),
                    livro.getTipo(),
                    imagensUrls
            );
        }).collect(toList());
    }
    //----------------------------------------------------------------------------------------------------------------------
    //----------------------------------------------------------------------------------------------------------------------


    public List<?> pesquisaTitulo(TituloDTO titulo) {
        List<LivroModel> livros = livroRepository.findByTitulo(titulo.titulo());
        if (livros.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Nenhum livro encontrado para o título informado.");
        }
        return livros.stream().map(livro -> {
            // Agora é uma lista de Strings
            List<String> imagensUrls = new ArrayList<>();

            if (livro.getImagem() != null && !livro.getImagem().isEmpty()) {
                // Converte a lista de objetos de imagem para uma lista apenas com as URLs (Strings)
                imagensUrls = livro.getImagem().stream()
                        .map(img -> img.getImagem())
                        .collect(toList());
            }


            return new LivroListagemDTO(
                    livro.getId_livro(),
                    livro.getUsuario_model().getId_usuario(),
                    livro.getUsuario_model().getNome_usuario(),
                    livro.getUsuario_model().getImagem_perfil(),
                    livro.getUsuario_model().getEmail(),
                    livro.getTitulo(),
                    livro.getPreco(),
                    livro.getGenero(),
                    livro.getDescricao(),
                    livro.getAutor(),
                    livro.getTipo(),
                    imagensUrls
            );
        }).collect(toList());
    }
    //----------------------------------------------------------------------------------------------------------------------
    //----------------------------------------------------------------------------------------------------------------------

    public List<?> pesquisaLivroId(IdDTO id_usuario) {
        // Altere a chamada aqui para usar a nova query:
        List<LivroModel> livros = livroRepository.findLivrosDisponiveisByUsuarioId(id_usuario.id_usuario());

        if (livros.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Nenhum livro disponível encontrado para o usuário informado.");
        }

        return livros.stream().map(livro -> {
            List<String> imagensUrls = new ArrayList<>();

            if (livro.getImagem() != null && !livro.getImagem().isEmpty()) {
                imagensUrls = livro.getImagem().stream()
                        .map(img -> img.getImagem())
                        .collect(Collectors.toList());
            }

            return new LivroListagemDTO(
                    livro.getId_livro(),
                    livro.getUsuario_model().getId_usuario(),
                    livro.getUsuario_model().getNome_usuario(),
                    livro.getUsuario_model().getImagem_perfil(),
                    livro.getUsuario_model().getEmail(),
                    livro.getTitulo(),
                    livro.getPreco(),
                    livro.getGenero(),
                    livro.getDescricao(),
                    livro.getAutor(),
                    livro.getTipo(),
                    imagensUrls
            );
        }).collect(Collectors.toList());
    }
    //----------------------------------------------------------------------------------------------------------------------
    //----------------------------------------------------------------------------------------------------------------------
    @Transactional
    public void favoritarLivro(Integer idUsuario, Integer idLivro) {
        // 1. Valida existência com um simples COUNT (sem carregar entidades nem fazer JOINs)
        if (!usuarioRepository.existsById(idUsuario)) {
            throw new IllegalArgumentException("Usuário não encontrado.");
        }
        if (!livroRepository.existsById(idLivro)) {
            throw new IllegalArgumentException("Livro não encontrado.");
        }

        // 2. Cria a chave composta
        FavoritoId favoritoId = new FavoritoId(idUsuario, idLivro);

        // 3. Valida se já foi favoritado
        if (favoritoRepository.existsById(favoritoId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Livro já favoritado por este usuário.");
        }

        // 4. Cria referências sem ir ao banco e salva
        Favorito favorito = new Favorito();
        favorito.setId(favoritoId);
        favorito.setUsuario(usuarioRepository.getReferenceById(idUsuario));
        favorito.setLivro(livroRepository.getReferenceById(idLivro));

        favoritoRepository.save(favorito);
    }
    //----------------------------------------------------------------------------------------------------------------------
    //----------------------------------------------------------------------------------------------------------------------
    @Transactional
    public void desfavoritarLivro(Integer idUsuario, Integer idLivro) {
        FavoritoId favoritoId = new FavoritoId(idUsuario, idLivro);

        if (favoritoRepository.existsById(favoritoId)) {
            favoritoRepository.deleteById(favoritoId);
        } else {
            throw new IllegalArgumentException("Favorito não encontrado.");
        }
    }
    //----------------------------------------------------------------------------------------------------------------------
    //----------------------------------------------------------------------------------------------------------------------
    public List<LivroListagemDTO> listarLivrosFavoritosDoUsuario(Integer idUsuario) {
        // 1. Busca os registros de favoritos brutos
        List<Favorito> favoritos = favoritoRepository.findByUsuarioId_usuario(idUsuario);

        // (Opcional) Verifica se está vazio e lança exceção, mantendo o padrão do seu outro método
        if (favoritos.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Nenhum livro favorito encontrado para o usuário informado.");
        }

        // 2. Extrai o LivroModel e já o converte para LivroListagemDTO
        return favoritos.stream()
                .map(Favorito::getLivro) // Primeiro extrai o Livro do Favorito
                .map(livro -> {          // Depois converte o Livro para DTO

                    List<String> imagensUrls = new ArrayList<>();

                    if (livro.getImagem() != null && !livro.getImagem().isEmpty()) {
                        // Converte a lista de objetos de imagem para uma lista apenas com as URLs
                        imagensUrls = livro.getImagem().stream()
                                .map(img -> img.getImagem())
                                .collect(Collectors.toList());
                    }

                    return new LivroListagemDTO(
                            livro.getId_livro(),
                            livro.getUsuario_model().getId_usuario(),
                            livro.getUsuario_model().getNome_usuario(),
                            livro.getUsuario_model().getImagem_perfil(),
                            livro.getUsuario_model().getEmail(),
                            livro.getTitulo(),
                            livro.getPreco(),
                            livro.getGenero(),
                            livro.getDescricao(),
                            livro.getAutor(),
                            livro.getTipo(),
                            imagensUrls
                    );
                }).collect(Collectors.toList());
    }

    public boolean verificarLivroFavorito(Integer idUsuario, Integer idLivro) {
        FavoritoId favoritoId = new FavoritoId(idUsuario, idLivro);
        return favoritoRepository.existsById(favoritoId);
    }
    //------------------------------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------------------------------
    public LivroListagemDTO buscarLivroCompletoPorId(int idLivro) {

        Optional<LivroModel> livroOpt = livroRepository.findById(idLivro);

        if (livroOpt.isPresent()) {
            LivroModel livro = livroOpt.get();
            UsuarioModel vendedor = livro.getUsuario_model();

            // Pega a lista de ImagensModel e extrai apenas as URLs (Strings)
            List<String> imagensStrings = livro.getImagem().stream()
                    .map(ImagensModel::getImagem)
                    .collect(Collectors.toList());

            // Retorna o SEU DTO já pronto
            return new LivroListagemDTO(
                    livro.getId_livro(),
                    vendedor.getId_usuario(),
                    vendedor.getNome_usuario(),
                    vendedor.getImagem_perfil(),
                    vendedor.getEmail(),
                    livro.getTitulo(),
                    livro.getPreco(),
                    livro.getGenero(),      // Campo extra que seu DTO pede
                    livro.getDescricao(),
                    livro.getAutor(),
                    livro.getTipo(),        // Campo extra que seu DTO pede
                    imagensStrings
            );
        }

        return null;
    }
    //------------------------------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------------------------------

    public void deletarLivro(Integer idLivro) {
        if (livroRepository.existsById(idLivro)) {
            livroRepository.deleteById(idLivro);
        } else {
            throw new IllegalArgumentException("Livro não encontrado.");
        }
    }
}
