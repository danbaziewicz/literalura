package br.com.baziewicz.literalura.dto;

import java.util.List;

public record ResultadoResponse(
        List<LivroResponse> results) {
}
