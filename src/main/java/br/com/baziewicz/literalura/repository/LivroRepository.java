package br.com.baziewicz.literalura.repository;

import br.com.baziewicz.literalura.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
}
