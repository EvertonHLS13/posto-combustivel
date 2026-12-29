package com.javanauta.posto_combustivel.service;

import com.javanauta.posto_combustivel.infrastructure.entities.BombasDeCombustivel;
import com.javanauta.posto_combustivel.infrastructure.repository.BombaDeCombustivelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BombadeCombustivelService {

    private final BombaDeCombustivelRepository repository;

    public void criar (BombasDeCombustivel bombasDeCombustivel){
        repository.save(bombasDeCombustivel);
    }


    public BombasDeCombustivel buscarBombaCombustivelPorId(Integer id){
       return repository.findById(id).orElseThrow
               (() -> new NullPointerException("Bomba de combustivel não encontrada pelo id: " + id ));
    }


    public List<BombasDeCombustivel> buscarBombasDeCombustivel(){
        return repository.findAll();
    }

    public void deletarBombaCombustivel(Integer id){
        repository.deleteById(id);
    }

    public void alterarBombaCombustivel(Integer id, BombasDeCombustivel bombasDeCombustivel){
        BombasDeCombustivel bomba = buscarBombaCombustivelPorId(id);
        bombasDeCombustivel.setId(bomba.getId());
        repository.save(bombasDeCombustivel);
    }

}
