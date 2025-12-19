package com.desafiofinal.api.produto.service;

 import com.desafiofinal.api.produto.model.produto;
 import com.desafiofinal.api.produto.repository.produtoRepository;
import org.springframework.stereotype.Service;

 import java.util.List;
 import java.util.Optional;

@Service
public class produtoService {

    private final produtoRepository produtoRepository;

    public produtoService(produtoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public produto salvar(produto produto) {
        return produtoRepository.save(produto);
    }

    public List<produto> listarTodos() {
        return produtoRepository.findAll();
    }

    public Optional<produto> buscarPorId(Long id) {
        return produtoRepository.findById(id);
    }

    public List<produto> buscarPorNome(String nome) {
        return produtoRepository.findByNome(nome);
    }

    public long contar() {
        return produtoRepository.count();
    }

    public void deletar(Long id) {
        produtoRepository.deleteById(id);
    }

}
