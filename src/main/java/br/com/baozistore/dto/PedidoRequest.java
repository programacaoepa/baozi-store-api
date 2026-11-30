package br.com.baozistore.dto;

/**
 * JSON recebido no POST/PUT de /pedidos.
 * Exemplo: { "clienteId": 1, "produtoId": 1, "quantidade": 6 }
 */
public record PedidoRequest(Long clienteId, Long produtoId, Integer quantidade) {
}
