package com.desafiofinal.api.pedido.controller;

import com .desafiofinal.api.pedido.model.pedido;
import com.desafiofinal.api.pedido.service.pedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class pedidoController {

    private final pedidoService pedidoService;

    public pedidoController(pedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public List<pedido> listarTodos(){
        return pedidoService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<pedido> buscarPorId(@PathVariable Long id){
        return pedidoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/contar")
    public long contarpedido(){
        return pedidoService.contar();
    }

    @PostMapping
    public pedido criar(@RequestBody pedido pedido){
        return pedidoService.salvar(pedido);
    }

    @DeleteMapping
    public  void deletar (@PathVariable Long id){
        pedidoService.deletar(id);
    }




}
