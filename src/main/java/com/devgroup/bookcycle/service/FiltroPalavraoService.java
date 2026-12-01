package com.devgroup.bookcycle.service;

import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

@Service
public class FiltroPalavraoService {

    // Adicione aqui todas as palavras que deseja censurar
    private static final List<String> PALAVRAS_PROIBIDAS = Arrays.asList(
            // Palavrões comuns
            "porra", "caralho", "merda", "bosta", "cacete",
            "puta", "putaria", "foda", "foder", "fodido",
            "fodida", "fudido", "fudida", "foda-se",
            "foder-se", "cu", "cuzão", "cuzona",
            "arrombado", "arrombada", "desgraça",
            "desgraçado", "desgraçada", "inferno",
            "buceta", "boceta", "piroca", "rola",
            "pau no cu",

            // Xingamentos e ofensas
            "idiota", "imbecil", "retardado", "retardada",
            "burro", "burra", "otário", "otária",
            "babaca", "trouxa", "palhaço", "palhaça",
            "vagabundo", "vagabunda", "corno", "corna",
            "escroto", "escrota", "nojento", "nojenta",
            "inútil", "lixo", "verme", "cretino",
            "cretina", "canalha", "ordinário",
            "ordinária", "safado", "safada", "pilantra",
            "maldito", "maldita", "fracassado",
            "fracassada", "desocupado", "desocupada",
            "jumento", "anta", "energúmeno", "desgraçado",
            "filho da puta", "filha da puta", "lazarento",
            "miserável", "vadia", "piranha", "cadela",
            "puto", "prostituta",

            // Expressões ofensivas
            "vai tomar no cu",
            "vai se foder",
            "vai à merda",
            "vai pro inferno",
            "vai pra puta que pariu",
            "puta que pariu",
            "puta merda",
            "vai se ferrar",
            "vai se lascar",
            "vai se danar",
            "vai cagar",
            "enfia no cu",
            "chupa meu pau",
            "pau no seu cu",
            "filho de uma puta",
            "vai pra casa do caralho",
            "vai pra merda",
            "seu merda",
            "seu lixo",
            "seu bosta",
            "vai à puta que te pariu",

            // Ofensas discriminatórias
            "viado", "veado", "boiola", "baitola",
            "bicha", "sapatão", "traveco", "macaco",
            "crioulo", "preto de merda",
            "nazista de merda", "aleijado",
            "mongoloide", "débil mental",

            // Abreviações
            "fdp", "vsf", "vtc", "vtnc", "pqp",
            "krl", "crl", "prr", "pnc", "tnc",
            "f0da", "f0der", "fud", "arromb",
            "f*d*p", "f.d.p", "v.s.f", "p.q.p",

            // Tentativas de burlar o filtro
            "p0rra", "p*rra", "p@rra", "porr@",
            "caralh0", "c@ralho", "c*ralho",
            "m3rda", "m*rda", "b0sta", "b*sta",
            "put@", "p*ta", "f0dase", "f0da-se",
            "f*da-se", "cuz@o", "cuz4o",
            "arromb@do", "arromb4do", "id10ta",
            "idi0ta", "v1ado", "vi@do",
            "p o r r a", "f o d a", "f d p", "v s f"
    );

    public String mascararTexto(String textoOriginal) {
        if (textoOriginal == null || textoOriginal.isBlank()) {
            return textoOriginal;
        }

        String textoFiltrado = textoOriginal;

        for (String palavra : PALAVRAS_PROIBIDAS) {
            // (?i) ignora maiúsculas e minúsculas
            // \\b garante que pegue apenas a palavra exata, não pedaços de outras palavras
            String regex = "(?i)\\b" + Pattern.quote(palavra) + "\\b";

            // Cria uma string de asteriscos do exato tamanho da palavra original
            String censura = "*".repeat(palavra.length());

            textoFiltrado = textoFiltrado.replaceAll(regex, censura);
        }

        return textoFiltrado;
    }
}