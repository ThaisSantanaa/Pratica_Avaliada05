package com.generation.infostore.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.generation.infostore.model.Pedido;
import com.generation.infostore.repository.PedidoRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pedidos")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class PedidoController {

	@Autowired
	private PedidoRepository pedidoRepository;

	@GetMapping
	public ResponseEntity<List<Pedido>> getAll() {

		return ResponseEntity.ok(pedidoRepository.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Pedido> getById(@PathVariable Long id) {

		return pedidoRepository.findById(id)

				.map(resposta -> ResponseEntity.ok(resposta))

				.orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
	}

	@GetMapping("/produto/{produto}")
	public ResponseEntity<Object> getAllBypedido(@PathVariable String produto) {

		return ResponseEntity.ok(pedidoRepository.findAllByProdutoContainingIgnoreCase(produto));
	}

	// consulta de maior que
	@GetMapping("/menorque/{valor}")
	public ResponseEntity<List<Pedido>> getAllMenorQue(@PathVariable BigDecimal valor) {
		return ResponseEntity.ok(pedidoRepository.findAllByValorLessThanEqualOrderByValor(valor));
	}

	// consulta de menor que
	@GetMapping("maiorque/{valor}")
	public ResponseEntity<List<Pedido>> getAllMaiorQue(@PathVariable BigDecimal valor) {
		return ResponseEntity.ok(pedidoRepository.findAllByValorGreaterThanEqualOrderByValor(valor));
	}

	@GetMapping("/descricao/{descricao}")
	public ResponseEntity<List<Pedido>> getAllByNome(@PathVariable String descricao) {

		return ResponseEntity.ok(pedidoRepository.findAllByDescricaoContainingIgnoreCase(descricao));

	}

	@PostMapping
	public ResponseEntity<Pedido> post(@Valid @RequestBody Pedido pedido) {

		pedido.setId(null);

		return ResponseEntity.status(HttpStatus.CREATED).body(pedidoRepository.save(pedido));
	}

	@PutMapping
	public ResponseEntity<Pedido> put(@Valid @RequestBody Pedido pedido) {

		return pedidoRepository.findById(pedido.getId())

				.map(resposta -> ResponseEntity.status(HttpStatus.CREATED).body(pedidoRepository.save(pedido)))

				.orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {

		Optional<Pedido> pedido = pedidoRepository.findById(id);

		if (pedido.isEmpty())
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);

		pedidoRepository.deleteById(id);
	}

}
