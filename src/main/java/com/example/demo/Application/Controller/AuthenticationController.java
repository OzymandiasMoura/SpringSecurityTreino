package com.example.demo.Application.Controller;

import com.example.demo.Application.Dtos.AuthenticationDto;
import com.example.demo.Application.Dtos.LoginResponseDto;
import com.example.demo.Application.Dtos.RegisterDto;
import com.example.demo.Application.Interfaces.UserRepository;
import com.example.demo.Domain.Entities.User;
import com.example.demo.Infrastruct.Security.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
public class AuthenticationController
{
    private final AuthenticationManager authenticationManager;
    @Autowired
    private UserRepository repository;
    @Autowired
    private TokenService tokenService;

    @Autowired
    public AuthenticationController(AuthenticationManager authenticationManager)
    {
        this.authenticationManager = authenticationManager;
    }
    @PostMapping("/login")
    public ResponseEntity login(@RequestBody AuthenticationDto user)
    {
        var userPassword = new UsernamePasswordAuthenticationToken(user.nome(), user.senha());
        var auth = this.authenticationManager.authenticate(userPassword);

        var token = tokenService.generateToken((User)auth.getPrincipal());

        return ResponseEntity.ok(new LoginResponseDto(token));
    }

    @PostMapping("/register")
    public ResponseEntity register(@RequestBody RegisterDto user)
    {
        if(this.repository.findUserByNome(user.nome()) != null)
        {
            return  ResponseEntity.badRequest().build();
        }

        String encryptedPassword = new BCryptPasswordEncoder().encode(user.senha());

        User newUser = new User(user.nome(), encryptedPassword, user.role());

        this.repository.save(newUser);
        return ResponseEntity.ok().build();
    }

}
