package com.gustavo.produto.Service;

import com.gustavo.produto.DTO.produtoDTO;
import com.gustavo.produto.Entity.Produto;
import com.gustavo.produto.Repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;


    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public List<Produto> listarTodos (){
        return repository.findAll();
    }

    public Produto save (produtoDTO DTO){
        Produto produto = new Produto();
       produto.setName(DTO.getName());
       produto.setPreco(DTO.getPreco());

       return repository.save(produto);
    }

    public Produto buscarPorId (Long id){
        return repository.findById(id).orElse(null);
    }

    public void Deletar (Long id){
        repository.deleteById(id);
    }

}
