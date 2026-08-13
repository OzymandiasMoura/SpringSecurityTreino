package com.example.demo.Application.Dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ProdutoResponseDto
{
    private int id;
    private String nome;
    private double preco;

}
