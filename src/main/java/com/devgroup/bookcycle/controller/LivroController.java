package com.devgroup.bookcycle.controller;

import com.devgroup.bookcycle.dto.livroDTO.livroRequest.*;
import com.devgroup.bookcycle.dto.livroDTO.brasilApi.LivroResponse;
import com.devgroup.bookcycle.dto.livroDTO.livroResponse.LivroListagemDTO;
import com.devgroup.bookcycle.dto.livroDTO.livroResponse.LivroResponseDTO;
import com.devgroup.bookcycle.dto.usuarioDTO.usuarioRequest.IdUsuarioRequest;
import com.devgroup.bookcycle.model.books.LivroModel;
import com.devgroup.bookcycle.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/book")
@CrossOrigin("*")
public class LivroController {

    @Autowired
    private LivroService livroService;

    @PostMapping(value = "/postLivro", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<LivroResponseDTO> cadastrarLivro(
            @ModelAttribute LivroModel livroModel,
            @RequestParam("idUsuario") Integer idUsuario,
            @RequestPart("arquivoImagens") List<MultipartFile> arquivoImagens) throws IOException {

        // Passa o livro, o id e os arquivos para o Service
        LivroModel livroSalvo = livroService.salvarLivroComImagens(livroModel, idUsuario, arquivoImagens);

        LivroResponseDTO responseDTO = new LivroResponseDTO();
        // ... mapeamento do DTO ...

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    //------------------------------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------------------------------
    @PostMapping("/pesquisarIsbn")
    public ResponseEntity<?> pesquisarLivroPorIsbn(@RequestBody LivroRequest isbn) {
        try {
            LivroResponse livro = livroService.pesquisaIsbn(isbn);
            return ResponseEntity.ok(livro);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(e.getMessage());
        }
    }

    //------------------------------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------------------------------
    @GetMapping("/LivrosFindAll")
    public ResponseEntity<List<?>> getAllLivros() {
        return ResponseEntity.ok(
                livroService.buscarTodosLivros()
        );
    }

    //------------------------------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------------------------------
    @PostMapping("/pesquisarGenero")
    public ResponseEntity<List<?>> pesquisarLivroPorGenero(@RequestBody GeneroDTO genero) {
        return ResponseEntity.ok(
                livroService.pesquisaGenero(genero)
        );
    }

    //------------------------------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------------------------------
    @PostMapping("/pesquisarTitulo")
    public ResponseEntity<List<?>> pesquisarLivroPorTitulo(@RequestBody TituloDTO titulo) {
        return ResponseEntity.ok(livroService.pesquisaTitulo(titulo)
        );
    }

    //------------------------------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------------------------------
    @PostMapping("/pesquisarId")
    public ResponseEntity<List<?>> pesquisarLivroPorId(@RequestBody IdDTO id_usuario) {
        return ResponseEntity.ok(livroService.pesquisaLivroId(id_usuario)
        );
    }

    //------------------------------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------------------------------
    @PostMapping("/favoritar")
    public ResponseEntity<String> favoritar(@RequestBody FavoritoRequestDTO request) {

        try {
            livroService.favoritarLivro(request.id_usuario(), request.id_livro());
            return ResponseEntity.status(HttpStatus.CREATED).body("Livro favoritado com sucesso!");
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    //------------------------------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------------------------------
    @DeleteMapping("/desfavoritar/{idUsuario}/{idLivro}")
    public ResponseEntity<String> desfavoritar(@PathVariable Integer idUsuario, @PathVariable Integer idLivro) {
        try {
            livroService.desfavoritarLivro(idUsuario, idLivro);
            return ResponseEntity.ok("Livro removido dos favoritos.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    //------------------------------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------------------------------
    @PostMapping("/listarFavoritos")
    public ResponseEntity<List<LivroListagemDTO>> listarFavoritos(@RequestBody IdUsuarioRequest id_usuario) {

        List<LivroListagemDTO> livrosFavoritados = livroService.listarLivrosFavoritosDoUsuario(id_usuario.id_usuario());

        if (livrosFavoritados.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(livrosFavoritados);
        }

        return ResponseEntity.ok(livrosFavoritados);
    }

    //------------------------------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------------------------------
    @PostMapping("/verificarFavorito")
    public ResponseEntity<Boolean> verificarFavorito(@RequestBody FavoritoRequestDTO request) {
        boolean isFavorito = livroService.verificarLivroFavorito(request.id_usuario(), request.id_livro());
        return ResponseEntity.ok(isFavorito);
    }
    //------------------------------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------------------------------
    @DeleteMapping("/deletarLivro/{idLivro}")
    public ResponseEntity<String> deletarLivro(@PathVariable Integer idLivro) {
        try {
            livroService.deletarLivro(idLivro);
            return ResponseEntity.ok("Livro deletado com sucesso.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
    @GetMapping("/{id}/detalhes")
    public ResponseEntity<LivroListagemDTO> buscarDetalhesDoLivro(@PathVariable("id") int idLivro) {

        LivroListagemDTO livroDetalhado = livroService.buscarLivroCompletoPorId(idLivro);

        if (livroDetalhado != null) {
            return ResponseEntity.ok(livroDetalhado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
