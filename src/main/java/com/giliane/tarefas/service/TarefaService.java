package com.giliane.tarefas.service;

import com.giliane.tarefas.model.Tarefa;
import com.giliane.tarefas.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository repository;

    public List<Tarefa> listar() {
        return repository.findAll();
    }

    public Tarefa salvar(Tarefa tarefa) {
        return repository.save(tarefa);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
    public Tarefa buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }
    public Tarefa atualizar(long id, Tarefa  novatarefa) {
        Tarefa tarefa = repository.findById(id).orElse(null);
        if (tarefa != null) {
            tarefa.setTitulo(novatarefa.getTitulo());
            tarefa.setDescricao(novatarefa.getDescricao());
            tarefa.setConcluida(novatarefa.isConcluida());
            return repository.save(tarefa);
        }

        return null;

    }
}