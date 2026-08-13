package com.example.demo.Application.Dtos;

import com.example.demo.Domain.Entities.UserRoles;

public record RegisterDto(String nome, String senha, UserRoles role)
{
}
