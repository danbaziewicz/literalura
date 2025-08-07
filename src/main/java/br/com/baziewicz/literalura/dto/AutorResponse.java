package br.com.baziewicz.literalura.dto;

public record AutorResponse(
        String name,
        Integer birth_year,
        Integer death_year
) {
}
