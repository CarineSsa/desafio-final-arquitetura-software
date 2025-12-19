package com.desafiofinal.api.pedido.service;

import com.desafiofinal.api.pedido.model.pedido;
import com.desafiofinal.api.pedido.repository.pedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class pedidoService {

    private final pedidoRepository pedidoRepository;

    public pedidoService(pedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public pedido salvar(pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    public List<pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public Optional<pedido> buscarPorId(Long id) {
        return pedidoRepository.findById(id);
    }

      public long contar() {
        return pedidoRepository.count();
    }

    public void deletar(Long id) {
        pedidoRepository.deleteById(id);
    }

}
