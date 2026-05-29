package com.petshop.api.service;

import com.petshop.api.entity.Cliente;
import com.petshop.api.exception.BusinessException;
import com.petshop.api.exception.ResourceNotFoundException;
import com.petshop.api.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository repository;

    public List<Cliente> listarTodos() {
        return repository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado: " + id));
    }

    public Cliente salvar(Cliente cliente) {
        repository.findByCpf(cliente.getCpf()).ifPresent(existing -> {
            throw new BusinessException("CPF já cadastrado: " + cliente.getCpf());
        });
        return repository.save(cliente);
    }

    public Cliente atualizar(Long id, Cliente dados) {
        Cliente cliente = buscarPorId(id);

        repository.findByCpf(dados.getCpf()).ifPresent(existing -> {
            if (!existing.getId().equals(id)) {
                throw new BusinessException("CPF já cadastrado: " + dados.getCpf());
            }
        });

        cliente.setNome(dados.getNome());
        cliente.setEmail(dados.getEmail());
        cliente.setTelefone(dados.getTelefone());
        cliente.setCpf(dados.getCpf());

        return repository.save(cliente);
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Cliente não encontrado: " + id);
        }
        repository.deleteById(id);
    }
}
