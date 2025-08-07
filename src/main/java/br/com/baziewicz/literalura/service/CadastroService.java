package br.com.baziewicz.literalura.service;

import br.com.baziewicz.literalura.api.ConsomeGutendexApi;
import br.com.baziewicz.literalura.dto.LivroResponse;
import br.com.baziewicz.literalura.dto.ResultadoResponse;
import br.com.baziewicz.literalura.model.Autor;
import br.com.baziewicz.literalura.model.Livro;
import br.com.baziewicz.literalura.repository.AutorRepository;
import br.com.baziewicz.literalura.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CadastroService {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;
    private final ConsomeGutendexApi api;

    public CadastroService(LivroRepository livroRepository, AutorRepository autorRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
        this.api = new ConsomeGutendexApi();
    }

    public void buscarLivroPorTitulo(String titulo) {
        ResultadoResponse resultado = api.buscarLivroPorTitulo(titulo);
        System.out.println(resultado); //teste para verificar resultado
        if (resultado.results().isEmpty()) {
            System.out.println("Nenhum livro encontrado com o título: " + titulo);
            return;
        }

        LivroResponse livroResponse = resultado.results().get(0);

        List<Autor> autores = new ArrayList<>();
        livroResponse.authors().forEach(a -> {
            Autor autor = new Autor();
            autor.setNome(a.name());
            autor.setAnoNascimento(a.birth_year());
            autor.setAnoFalecimento(a.death_year());
            autores.add(autorRepository.save(autor));
        });

        Livro livro = new Livro();
        livro.setTitulo(livroResponse.title());
        livro.setIdioma(livroResponse.languages().get(0));
        livro.setAutores(autores);

        livroRepository.save(livro);

        System.out.println("Livro salvo com sucesso!");
    }

    public List<Livro> listarLivros() {
        return livroRepository.findAll();
    }

    public List<Autor> listarAutores() {
        return autorRepository.findAll();
    }

    public List<Autor> listarAutoresVivosEmAno(int ano) {
        return autorRepository.findAll().stream()
                .filter(a -> (a.getAnoNascimento() != null && a.getAnoNascimento() <= ano)
                        && (a.getAnoFalecimento() == null || a.getAnoFalecimento() >= ano))
                .toList();
    }

    public List<Livro> listarLivrosPorIdioma(String idioma) {
        return livroRepository.findAll().stream()
                .filter(l -> l.getIdioma().equalsIgnoreCase(idioma))
                .toList();
    }
}
