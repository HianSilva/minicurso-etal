package com.example.tarefas.dto;

public record TarefaResponse(
		Long id,
		String titulo,
		String descricao,
		boolean concluida) {
}
