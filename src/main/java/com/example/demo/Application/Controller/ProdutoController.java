package com.example.demo.Application.Controller;

import com.example.demo.Application.Dtos.Mappper.ProdutoMapper;
import com.example.demo.Application.Dtos.ProdutoRequestDto;
import com.example.demo.Application.Dtos.ProdutoResponseDto;
import com.example.demo.Application.Services.ProdutoService;
import com.example.demo.Domain.Entities.Produto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/produtos")
public class ProdutoController
{
    private ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService)
    {
        this.produtoService= produtoService;
    }

    @PostMapping("/criar")
    public ResponseEntity<ProdutoResponseDto> saveProduto(@RequestBody ProdutoRequestDto produto)
    {
        Produto p = ProdutoMapper.requestDtoToEntity(produto);

        Produto response = produtoService.save(p);
        ProdutoResponseDto responseDto = ProdutoMapper.entityToResponseDto(response);

        URI location = URI.create("/produtos/" + response.getId());

        return ResponseEntity.created(location).body(responseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponseDto> getProduto(@PathVariable int id)
    {
        Produto p  = produtoService.findById(id);
        ProdutoResponseDto responseDto = ProdutoMapper.entityToResponseDto(p);

        return ResponseEntity.ok(responseDto);
    }
}
