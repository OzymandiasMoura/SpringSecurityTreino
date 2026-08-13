package com.example.demo.Application.Services;

import com.example.demo.Application.Exception.InvalidArgsException;
import com.example.demo.Application.Interfaces.ProdutoRepository;
import com.example.demo.Domain.Entities.Produto;
import org.springframework.stereotype.Service;

@Service
public class ProdutoService
{
    private ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository)
    {
        this.produtoRepository = produtoRepository;
    }

    public Produto findById(int id)
    {
        return produtoRepository.findProdutoById(id).orElseThrow(() -> new InvalidArgsException("Id não encontrado"));
    }

    public Produto save(Produto produto)
    {
        return produtoRepository.save(produto);
    }
}
