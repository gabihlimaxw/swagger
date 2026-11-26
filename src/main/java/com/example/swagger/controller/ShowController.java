package com.example.swagger.controller;

import com.example.swagger.dtos.ShowRequest;
import com.example.swagger.dtos.ShowResponse;
import com.example.swagger.service.ShowService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/shows")
@Tag(name = "Shows", description = "Gerenciamento dos shows do Luan Santana")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    @GetMapping
    @Operation(summary = "Listar todos os shows")
    public List<ShowResponse> listarTodos() {

        return showService.listarTodos();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar show pelo ID")
    public ShowResponse buscarPorId(@PathVariable Long id) {

        return showService.buscarPorId(id);
    }

    @PostMapping
    @Operation(summary = "Cadastrar um novo show")
    public ResponseEntity<ShowResponse> cadastrar(
            @Valid @RequestBody ShowRequest requisicao) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(showService.cadastrar(requisicao));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar um show")
    public ShowResponse atualizar(
            @PathVariable Long id,
            @Valid @RequestBody ShowRequest requisicao) {

        return showService.atualizar(id, requisicao);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir um show")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        showService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}