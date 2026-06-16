package com.projeto.lojacamisas.repository;

import com.projeto.lojacamisas.domain.Camisa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CamisaRepository extends JpaRepository<Camisa, Long> {
}