package com.example.demo.Application.Dtos.Mappper;

import com.example.demo.Application.Dtos.ProdutoRequestDto;
import com.example.demo.Application.Dtos.ProdutoResponseDto;
import com.example.demo.Domain.Entities.Produto;

public class ProdutoMapper
{
    public static Produto requestDtoToEntity(ProdutoRequestDto produto)
    {
        Produto produtoEntity = new Produto();
        produtoEntity.setNome(produto.getNome());
        produtoEntity.setPreco(produto.getPreco());

        return produtoEntity;
    }

    public static ProdutoResponseDto entityToResponseDto(Produto produto)
    {
        ProdutoResponseDto produtoResponseDto = new ProdutoResponseDto();
        produtoResponseDto.setId(produto.getId());
        produtoResponseDto.setNome(produto.getNome());
        produtoResponseDto.setPreco(produto.getPreco());

        return produtoResponseDto;
    }
}
