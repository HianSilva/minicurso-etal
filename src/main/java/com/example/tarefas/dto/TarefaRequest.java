package com.example.tarefas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TarefaRequest(
		@NotBlank(message = "O título é obrigatório") String titulo,
		@Size(max = 500, message = "A descrição deve ter no máximo 500 caracteres") String descricao,
		boolean concluida) {
}
