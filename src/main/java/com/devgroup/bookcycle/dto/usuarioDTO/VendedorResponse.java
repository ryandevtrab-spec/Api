package com.devgroup.bookcycle.dto.usuarioDTO;

public record VendedorResponse(
        Integer id_usuario,
        String nome_usuario,
        String email,
        String imagem_perfil,
        String telefone
) {
}
