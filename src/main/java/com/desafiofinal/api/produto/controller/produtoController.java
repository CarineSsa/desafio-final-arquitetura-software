package com.desafiofinal.api.produto.controller;


import com.desafiofinal.api.cliente.model.Cliente;
import com.desafiofinal.api.produto.model.produto;
import com.desafiofinal.api.produto.service.produtoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;


import java.util.List;

@RestController
@RequestMapping("/produtos")
public class produtoController {

    private final produtoService produtoService;

    public produtoController(produtoService produtoService){
        this.produtoService = produtoService;
    }

    @GetMapping
    public List<produto> listarTodos() {
        return produtoService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<produto> buscarPorId(@PathVariable Long id) {
        return produtoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/nome/{nome}")
    public List<produto> buscarPorNome(@PathVariable String nome) {
        return produtoService.buscarPorNome(nome);
    }

    @GetMapping("/contar")
    public long contarproduto() {
        return produtoService.contar();
    }

    @PostMapping
    public produto criar(@RequestBody produto produto) {
        return produtoService.salvar(produto);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        produtoService.deletar(id);
    }


}
