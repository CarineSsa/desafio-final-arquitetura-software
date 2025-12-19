package com.desafiofinal.api.pedido.repository;

import com.desafiofinal.api.pedido.model.pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface pedidoRepository extends JpaRepository<pedido, Long>  {

}

