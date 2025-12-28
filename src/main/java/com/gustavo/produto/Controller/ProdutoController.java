package com.gustavo.produto.Controller;

import com.gustavo.produto.DTO.produtoDTO;
import com.gustavo.produto.Entity.Produto;
import com.gustavo.produto.Service.ProdutoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "produtos")
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Produto> listarTodos (){
        return service.listarTodos();
    }

    @PostMapping
    public ResponseEntity<Produto> salvar (@RequestBody produtoDTO DTO){
        Produto produto = service.save(DTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(produto);
    }

    @GetMapping("/{id}")
    public Produto BuscarPorId(@PathVariable Long id){
        return service.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> DeletarPorId(@PathVariable Long id){
        service.Deletar(id);
        return ResponseEntity.noContent().build();
    }

}
