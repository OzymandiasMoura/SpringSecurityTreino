package com.example.demo.Domain.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@Table(name = "Usuarios")
public class User implements UserDetails
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nome;
    private String senha;
    @Enumerated(EnumType.STRING)
    private UserRoles role;

    public User(String nome, String senha, UserRoles role)
    {
        this.nome = nome;
        this.senha = senha;
        this.role = role;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities()
    {
        if(this.role == UserRoles.ADMIN)
        {
            return List.of(new SimpleGrantedAuthority("ROLE_ADMIN"), new SimpleGrantedAuthority("ROLE_VENDEDOR"), new SimpleGrantedAuthority("ROLE_GERENTE"));
        }
        else if(this.role == UserRoles.GERENTE)
        {
            return List.of(new SimpleGrantedAuthority("ROLE_GERENTE"),  new SimpleGrantedAuthority("ROLE_VENDEDOR"));
        }
        else
        {
            return List.of(new SimpleGrantedAuthority("ROLE_VENDEDOR"));
        }
    }

    @Override
    public @Nullable String getPassword()
    {
        return senha;
    }

    @Override
    public String getUsername()
    {
        return nome;
    }
}
