package com.weg.cadastro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.weg.cadastro.model.Pedido;

import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    List<Pedido> findByClienteId(Long clienteId);

    List<Pedido> findByClienteNomeContainingIgnoreCase(String nome);

    List<Pedido> findByIdAndDescricao(Long id, String descricao);

    List<Pedido> findByClienteIdOrderById(Long clienteId);
}
