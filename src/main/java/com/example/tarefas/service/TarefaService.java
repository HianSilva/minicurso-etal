package com.example.tarefas.service;

import java.util.List;

import com.example.tarefas.dto.TarefaRequest;
import com.example.tarefas.dto.TarefaResponse;
import com.example.tarefas.exception.TarefaNaoEncontradaException;
import com.example.tarefas.model.Tarefa;
import com.example.tarefas.repository.TarefaRepository;

import org.springframework.stereotype.Service;

@Service
public class TarefaService {

	private final TarefaRepository repo;

	public TarefaService(TarefaRepository repo) {
		this.repo = repo;
	}

	public List<TarefaResponse> listar() {
		return repo.findAll().stream().map(this::toResponse).toList();
	}

	public TarefaResponse buscar(Long id) {
		return toResponse(carregar(id));
	}

	public TarefaResponse criar(TarefaRequest req) {
		Tarefa tarefa = new Tarefa();
		aplicar(tarefa, req);
		return toResponse(repo.save(tarefa));
	}

	public TarefaResponse atualizar(Long id, TarefaRequest req) {
		Tarefa tarefa = carregar(id);
		aplicar(tarefa, req);
		return toResponse(repo.save(tarefa));
	}

	public void apagar(Long id) {
		repo.delete(carregar(id));
	}

	private Tarefa carregar(Long id) {
		return repo.findById(id).orElseThrow(() -> new TarefaNaoEncontradaException(id));
	}

	private void aplicar(Tarefa tarefa, TarefaRequest req) {
		tarefa.setTitulo(req.titulo());
		tarefa.setDescricao(req.descricao());
		tarefa.setConcluida(req.concluida());
	}

	private TarefaResponse toResponse(Tarefa tarefa) {
		return new TarefaResponse(
				tarefa.getId(),
				tarefa.getTitulo(),
				tarefa.getDescricao(),
				tarefa.isConcluida());
	}

}
