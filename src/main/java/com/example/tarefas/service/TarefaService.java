package com.example.tarefas.service;

import java.util.List;

import com.example.tarefas.model.Tarefa;
import com.example.tarefas.repository.TarefaRepository;

import org.springframework.stereotype.Service;

@Service
public class TarefaService {

	private final TarefaRepository repo;

	public TarefaService(TarefaRepository repo) {
		this.repo = repo;
	}

	public List<Tarefa> listar() {
		return repo.findAll();
	}

	public Tarefa buscar(Long id) {
		return repo.findById(id).orElseThrow();
	}

	public Tarefa criar(Tarefa tarefa) {
		tarefa.setId(null);
		return repo.save(tarefa);
	}

	public Tarefa atualizar(Long id, Tarefa dados) {
		Tarefa tarefa = buscar(id);
		tarefa.setTitulo(dados.getTitulo());
		tarefa.setDescricao(dados.getDescricao());
		tarefa.setConcluida(dados.isConcluida());
		return repo.save(tarefa);
	}

	public void apagar(Long id) {
		repo.delete(buscar(id));
	}

}
