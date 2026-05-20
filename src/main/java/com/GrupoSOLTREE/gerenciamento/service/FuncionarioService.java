package com.GrupoSOLTREE.gerenciamento.service;

import com.GrupoSOLTREE.gerenciamento.model.Funcionario;
import com.GrupoSOLTREE.gerenciamento.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository repository;

    public List<Funcionario> listarTodos() {
        return repository.findAll();
    }
    public void apagarTodos() {
        repository.deleteAll();
    }
    public Funcionario salvar(Funcionario f) {
        return repository.save(f);
    }

    public Funcionario buscarPorId(Long id) {
        Optional<Funcionario> f = repository.findById(id);
        return f.orElse(null);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }


}