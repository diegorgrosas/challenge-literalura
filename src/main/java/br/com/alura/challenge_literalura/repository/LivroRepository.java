package br.com.alura.challenge_literalura.repository;

import br.com.alura.challenge_literalura.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
}
