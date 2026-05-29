package com.petshop.api.service;

import com.petshop.api.dto.ItemPedidoRequest;
import com.petshop.api.dto.PedidoRequest;
import com.petshop.api.entity.*;
import com.petshop.api.exception.BusinessException;
import com.petshop.api.exception.ResourceNotFoundException;
import com.petshop.api.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteService clienteService;
    private final ProdutoService produtoService;

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado: " + id));
    }

    public List<Pedido> listarPorCliente(Long clienteId) {
        clienteService.buscarPorId(clienteId);
        return pedidoRepository.findByClienteId(clienteId);
    }

    @Transactional
    public Pedido criar(PedidoRequest request) {
        Cliente cliente = clienteService.buscarPorId(request.getClienteId());

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);

        if (request.getStatus() != null) {
            pedido.setStatus(request.getStatus());
        }

        for (ItemPedidoRequest itemRequest : request.getItens()) {
            Produto produto = produtoService.buscarPorId(itemRequest.getProdutoId());

            if (produto.getEstoque() < itemRequest.getQuantidade()) {
                throw new BusinessException(
                        "Estoque insuficiente para o produto '" + produto.getNome() +
                                "'. Disponível: " + produto.getEstoque()
                );
            }

            ItemPedido item = new ItemPedido();
            item.setPedido(pedido);
            item.setProduto(produto);
            item.setQuantidade(itemRequest.getQuantidade());
            item.setPrecoUnitario(produto.getPreco());

            produto.setEstoque(produto.getEstoque() - itemRequest.getQuantidade());
            produtoService.salvar(produto);

            pedido.getItens().add(item);
        }

        return pedidoRepository.save(pedido);
    }

    public Pedido atualizarStatus(Long id, StatusPedido status) {
        Pedido pedido = buscarPorId(id);
        pedido.setStatus(status);
        return pedidoRepository.save(pedido);
    }

    @Transactional
    public void deletar(Long id) {
        Pedido pedido = buscarPorId(id);

        for (ItemPedido item : pedido.getItens()) {
            Produto produto = item.getProduto();
            produto.setEstoque(produto.getEstoque() + item.getQuantidade());
            produtoService.salvar(produto);
        }

        pedidoRepository.delete(pedido);
    }
}
