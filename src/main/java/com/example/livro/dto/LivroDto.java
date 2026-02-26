package com.example.livro.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LivroDto (@NotBlank String titulo, @NotBlank String autor, @NotNull int ano){

}
