package com.projeto.lojacamisas.service;

import com.projeto.lojacamisas.domain.Cliente;
import com.projeto.lojacamisas.repository.ClienteRepository;
import com.projeto.lojacamisas.util.ValidadorCpf;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public Cliente criar(Cliente cliente) {
        if (!ValidadorCpf.isValido(cliente.getCpf())) {
            throw new IllegalArgumentException("Erro: CPF inválido.");
        }
        if (repository.existsByCpf(cliente.getCpf())) {
            throw new IllegalArgumentException("Erro: CPF já cadastrado.");
        }
        if (repository.existsByEmail(cliente.getEmail())) {
            throw new IllegalArgumentException("Erro: Email já cadastrado.");
        }
        return repository.save(cliente);
    }

    public List<Cliente> listarTodos() {
        return repository.findAll();
    }

    public Optional<Cliente> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}