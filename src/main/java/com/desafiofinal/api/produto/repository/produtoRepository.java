package com.desafiofinal.api.produto.repository;

import com.desafiofinal.api.produto.model.produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface produtoRepository extends JpaRepository<produto, Long> {

    List<produto> findByNome(String nome);
}
