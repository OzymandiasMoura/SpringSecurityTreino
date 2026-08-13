package com.example.demo.Application.Interfaces;

import com.example.demo.Domain.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

public interface UserRepository extends JpaRepository<User, Integer>
{
    UserDetails findUserByNome(String nome);
}
