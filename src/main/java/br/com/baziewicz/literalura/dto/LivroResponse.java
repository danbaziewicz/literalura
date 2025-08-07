package br.com.baziewicz.literalura.dto;

import java.util.List;

public record LivroResponse(
        String title,
        List<AutorResponse> authors,
        List<String> languages
) {
}
