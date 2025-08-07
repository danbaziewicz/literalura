package br.com.baziewicz.literalura.repository;

import br.com.baziewicz.literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<Autor, Long> {
}
