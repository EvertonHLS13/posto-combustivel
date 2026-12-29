package com.javanauta.posto_combustivel.controller;

import com.javanauta.posto_combustivel.infrastructure.entities.BombasDeCombustivel;
import com.javanauta.posto_combustivel.infrastructure.entities.TiposDeCombustivel;
import com.javanauta.posto_combustivel.service.BombadeCombustivelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/bombasDeCombustivel")
public class BombasDeCombustivelController {

    private final BombadeCombustivelService bombadeCombustivelService;

    @PostMapping
    public ResponseEntity<Void> criar(@RequestBody BombasDeCombustivel bombasDeCombustivel){
         bombadeCombustivelService.criar(bombasDeCombustivel);
         return ResponseEntity.accepted().build();
    }

    @GetMapping
    public ResponseEntity<List<BombasDeCombustivel>> buscarBombasdeCombustivel(){
        return ResponseEntity.ok(bombadeCombustivelService.buscarBombasDeCombustivel());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BombasDeCombustivel> buscarTiposdeCombustivelPorId(@PathVariable(name = "id") Integer id){
        return ResponseEntity.ok(bombadeCombustivelService.buscarBombaCombustivelPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTiposdeCombustivelPorId(@PathVariable(name = "id") Integer id){
        bombadeCombustivelService.deletarBombaCombustivel(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> alterarTipoDeCombustivel(@RequestParam(name = "id") Integer id,
                                                             @RequestBody BombasDeCombustivel bombasDeCombustivel){
        bombadeCombustivelService.alterarBombaCombustivel(id, bombasDeCombustivel);
        return ResponseEntity.ok().build();
        
    }


}
