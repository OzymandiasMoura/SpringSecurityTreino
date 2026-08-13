package com.example.demo.Application.Interfaces;

import com.example.demo.Domain.Entities.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProdutoRepository extends JpaRepository<Produto, Integer>
{
    Produto save(Produto produto);

    Optional<Produto> findProdutoById(int id);
}
