package com.davStudyDouva.crudBasicStudy.controller;

import com.davStudyDouva.crudBasicStudy.entitys.Produto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.davStudyDouva.crudBasicStudy.service.ProdutoService;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5174")
@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    ProdutoService service;

    @PostMapping
    public ResponseEntity<Produto> inserirProduto(@RequestBody Produto produto){
        Produto novo =  service.salvarProduto(produto);
        return ResponseEntity.status(201).body(novo);
    }

    @GetMapping
    public ResponseEntity<List<Produto>> listarProdutos(){
        return ResponseEntity.ok().body(service.listarProdutos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarProdutoPorId(@PathVariable Long id){
        Produto produto = service.buscarProdutoPorId(id);

        if(produto == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body(produto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizarProdutoPorId(@PathVariable Long id, @RequestBody Produto produto){
        Produto atualizado = service.atualizarPorId(id, produto);

        if(atualizado == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().body(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Produto> deletarProdutoPorId(@PathVariable Long id){
        service.deletarProdutoPorId(id);
        return ResponseEntity.noContent().build();
    }
}
