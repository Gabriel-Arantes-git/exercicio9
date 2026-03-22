package com.exercicios.exercicio9.repository;

import com.exercicios.exercicio9.entity.Projeto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjetoRepository extends JpaRepository<Projeto, Long> {
}
