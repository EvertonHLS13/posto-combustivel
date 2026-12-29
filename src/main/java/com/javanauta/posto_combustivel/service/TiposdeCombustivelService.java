package com.javanauta.posto_combustivel.service;

import com.javanauta.posto_combustivel.infrastructure.entities.BombasDeCombustivel;
import com.javanauta.posto_combustivel.infrastructure.entities.TiposDeCombustivel;
import com.javanauta.posto_combustivel.infrastructure.repository.BombaDeCombustivelRepository;
import com.javanauta.posto_combustivel.infrastructure.repository.TipoDeCombustivelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TiposdeCombustivelService {

    private final TipoDeCombustivelRepository repository;

    public void criar(TiposDeCombustivel tiposDeCombustivel) {
        tiposDeCombustivel.setId(null);
        repository.save(tiposDeCombustivel);
    }

    public TiposDeCombustivel buscarTiposDeCombustivelPorId(Integer id){
       return repository.findById(id).orElseThrow
               (() -> new NullPointerException("Tpo de combustivel não encontrada pelo id: " + id ));
    }


    public List<TiposDeCombustivel> buscarTiposDeCombustivel(){
        return repository.findAll();
    }

    public void deletarTiposCombustivel(Integer id){
        repository.deleteById(id);
    }

    public void alterarTiposDeCombustivel(Integer id, TiposDeCombustivel bombasDeCombustivel){
        TiposDeCombustivel tipos = buscarTiposDeCombustivelPorId(id);
        bombasDeCombustivel.setId(tipos.getId());
        repository.save(bombasDeCombustivel);
    }

}
