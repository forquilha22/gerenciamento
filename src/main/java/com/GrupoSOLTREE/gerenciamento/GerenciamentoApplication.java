package com.GrupoSOLTREE.gerenciamento;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GerenciamentoApplication {

    public static void main(String[] args) {
        SpringApplication.run(GerenciamentoApplication.class, args);

    }
}