package com.example.tarefas.controller;

import java.util.List;

import com.example.tarefas.model.Tarefa;
import com.example.tarefas.service.TarefaService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

	private final TarefaService service;

	public TarefaController(TarefaService service) {
		this.service = service;
	}

	@GetMapping
	public List<Tarefa> listar() {
		return service.listar();
	}

	@GetMapping("/{id}")
	public Tarefa buscar(@PathVariable Long id) {
		return service.buscar(id);
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Tarefa criar(@RequestBody Tarefa tarefa) {
		return service.criar(tarefa);
	}

	@PutMapping("/{id}")
	public Tarefa atualizar(@PathVariable Long id, @RequestBody Tarefa tarefa) {
		return service.atualizar(id, tarefa);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void apagar(@PathVariable Long id) {
		service.apagar(id);
	}

}
