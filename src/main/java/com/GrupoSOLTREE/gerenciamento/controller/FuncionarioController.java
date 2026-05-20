package com.GrupoSOLTREE.gerenciamento.controller;

import com.GrupoSOLTREE.gerenciamento.model.Funcionario;
import com.GrupoSOLTREE.gerenciamento.service.FuncionarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

    private final FuncionarioService service;

    public FuncionarioController(FuncionarioService service) {
        this.service = service;
    }

    @GetMapping
    public List<Funcionario> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public Funcionario criar(@RequestBody Funcionario f) {
        return service.salvar(f);
    }

    @GetMapping("/{id}")
    public Funcionario buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Funcionario atualizar(@PathVariable Long id, @RequestBody Funcionario f) {
        f.setId(id);
        return service.salvar(f);
    }
    @DeleteMapping
    public void apagarTodos() {
        service.apagarTodos();
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}