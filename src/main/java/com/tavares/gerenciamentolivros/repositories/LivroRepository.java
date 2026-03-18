package com.tavares.gerenciamentolivros.repositories;

import com.tavares.gerenciamentolivros.models.LivroModels;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LivroRepository extends JpaRepository<LivroModels, Long> {
}
