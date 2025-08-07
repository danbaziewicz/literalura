package br.com.baziewicz.literalura.principal;

import br.com.baziewicz.literalura.service.CadastroService;
import br.com.baziewicz.literalura.model.Autor;
import br.com.baziewicz.literalura.model.Livro;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class Principal implements CommandLineRunner {

    private final CadastroService service;

    public Principal(CadastroService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {
        Scanner sc = new Scanner(System.in);
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\nEscolha o número de sua opção:");
            System.out.println("1 - Buscar livro pelo título");
            System.out.println("2 - Listar livros registrados");
            System.out.println("3 - Listar autores registrados");
            System.out.println("4 - Listar autores vivos em um determinado ano");
            System.out.println("5 - Listar livros em um determinado idioma");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Digite o título do livro: ");
                    String titulo = sc.nextLine();
                    service.buscarLivroPorTitulo(titulo);
                    System.out.println("Livro: " + titulo); //teste para verificar string digitada
                }
                case 2 -> {
                    List<Livro> livros = service.listarLivros();
                    livros.forEach(l -> System.out.println("Título: " + l.getTitulo() + ", Idioma: " + l.getIdioma()));
                }
                case 3 -> {
                    List<Autor> autores = service.listarAutores();
                    autores.forEach(a -> System.out.println("Autor: " + a.getNome()));
                }
                case 4 -> {
                    System.out.print("Digite o ano: ");
                    int ano = sc.nextInt();
                    sc.nextLine();
                    List<Autor> autores = service.listarAutoresVivosEmAno(ano);
                    autores.forEach(a -> System.out.println("Autor vivo no ano " + ano + ": " + a.getNome()));
                }
                case 5 -> {
                    System.out.print("Digite o idioma: ");
                    String idioma = sc.nextLine();
                    List<Livro> livros = service.listarLivrosPorIdioma(idioma);
                    livros.forEach(l -> System.out.println("Livro: " + l.getTitulo()));
                }
                case 0 -> System.out.println("Encerrando aplicação.");
                default -> System.out.println("Opção inválida.");
            }
        }
        sc.close();
    }
}
