package br.com.baziewicz.literalura.api;

import br.com.baziewicz.literalura.dto.ResultadoResponse;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class ConsomeGutendexApi {

    private final RestTemplate restTemplate = new RestTemplate();

    public ResultadoResponse buscarLivroPorTitulo(String titulo) {
        try {
            String tituloCodificado = URLEncoder.encode(titulo, StandardCharsets.UTF_8);
            String url = "https://gutendex.com/books/?search=" + tituloCodificado;

            ResponseEntity<ResultadoResponse> response = restTemplate.getForEntity(
                    url,
                    ResultadoResponse.class
            );

            return response.getBody();
        } catch (Exception e) {
            System.out.println("Erro ao buscar livro: " + e.getMessage());
            return new ResultadoResponse(List.of());
        }
    }
}
