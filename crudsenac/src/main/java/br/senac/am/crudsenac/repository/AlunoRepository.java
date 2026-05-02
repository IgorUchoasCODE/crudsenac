package br.senac.am.crudsenac.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.senac.am.crudsenac.model.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Integer> {
}

