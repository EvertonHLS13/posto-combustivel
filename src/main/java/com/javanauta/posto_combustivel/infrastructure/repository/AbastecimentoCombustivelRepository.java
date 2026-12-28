package com.javanauta.posto_combustivel.infrastructure.repository;

import com.javanauta.posto_combustivel.infrastructure.entities.Abastecimento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AbastecimentoCombustivelRepository extends JpaRepository<Abastecimento, Integer> {
}
