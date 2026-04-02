package com.davStudyDouva.crudBasicStudy.service;

import com.davStudyDouva.crudBasicStudy.entitys.Produto;
import com.davStudyDouva.crudBasicStudy.entitys.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public Produto salvarProduto(Produto produto){
        return produtoRepository.save(produto);
    }

    public List<Produto> listarProdutos(){
        return produtoRepository.findAll();
    }

    public Produto buscarProdutoPorId(Long id){
        return produtoRepository.findById(id).orElse(null);
    }

    public Produto atualizarPorId(Long id, Produto produto){
        Produto existente = buscarProdutoPorId(id);

        if(existente != null){
            existente.setNome(produto.getNome());
            existente.setPreco(produto.getPreco());
            existente.setQuantidade(produto.getQuantidade());

            return produtoRepository.save(existente);
        }
        return null;
    }

    public void deletarProdutoPorId(Long id){
        produtoRepository.deleteById(id);
    }
}
