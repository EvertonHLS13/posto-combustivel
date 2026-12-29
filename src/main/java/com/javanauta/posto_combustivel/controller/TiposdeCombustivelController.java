package com.javanauta.posto_combustivel.controller;

import com.javanauta.posto_combustivel.infrastructure.entities.Abastecimento;
import com.javanauta.posto_combustivel.infrastructure.entities.TiposDeCombustivel;
import com.javanauta.posto_combustivel.service.TiposdeCombustivelService;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.LifecycleState;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tiposDeCombustivel")
public class TiposdeCombustivelController {

    private final TiposdeCombustivelService tiposdeCombustivelService;

    @PostMapping
    public ResponseEntity<Void> criar(@RequestBody TiposDeCombustivel tiposDeCombustivel) {
        tiposdeCombustivelService.criar(tiposDeCombustivel);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<TiposDeCombustivel>> buscarTiposdeCombustivel(){
        return ResponseEntity.ok(tiposdeCombustivelService.buscarTiposDeCombustivel());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TiposDeCombustivel> buscarTiposdeCombustivelPorId(@PathVariable(name = "id") Integer id){
        return ResponseEntity.ok(tiposdeCombustivelService.buscarTiposDeCombustivelPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTiposdeCombustivelPorId(@PathVariable(name = "id") Integer id){
        tiposdeCombustivelService.deletarTiposCombustivel(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> alterarTipoDeCombustivel(@RequestParam(name = "id") Integer id,
                                                             @RequestBody TiposDeCombustivel tiposDeCombustivel){
        tiposdeCombustivelService.alterarTiposDeCombustivel(id, tiposDeCombustivel);
        return ResponseEntity.ok().build();

    }


}
