package com.sistemacadastros.Service;

import java.util.*;
import org.springframework.stereotype.Service;

import com.sistemacadastros.Model.Contato;
import com.sistemacadastros.Repository.ContatoRepository;


@Service

public class ContatoService {

    private final ContatoRepository repository;

    public ContatoService(ContatoRepository repository) {
        this.repository = repository;
    }

    public List<Contato> listarTodos() {
        return repository.findAll();
    }

    public Contato buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contato não encontrado"));
    }

    public Contato criar(Contato contato) {
        repository.findByEmail(contato.getEmail())
                .ifPresent(c -> {
                    throw new RuntimeException("Email já cadastrado");
                });
        return repository.save(contato);
    }

    public Contato atualizar(Long id, Contato contatoAtualizado) {

        Contato contato = buscarPorId(id);

        contato.setNome(contatoAtualizado.getNome());
        contato.setEmail(contatoAtualizado.getEmail());
        contato.setTelefone(contatoAtualizado.getTelefone());

        repository.findByEmail(contatoAtualizado.getEmail())
                .ifPresent(c -> {
                    if (!c.getId().equals(id)) {
                        throw new RuntimeException("Email já cadastrado");
                    }
                });

        return repository.save(contato);
    }

    public void deletar(Long id) {
        Contato contato = buscarPorId(id);
        repository.delete(contato);
    }

    public List<Contato> pesquisarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

}
