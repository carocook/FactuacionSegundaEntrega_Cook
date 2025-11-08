package com.coderhouse.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.coderhouse.models.Cliente;
import com.coderhouse.responses.ErrorResponse;
import com.coderhouse.services.ClienteService;
import com.coderhouse.dto.AsociarProductoClienteDTO;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public ResponseEntity<List<Cliente>> getAllClientes() {
        try {
            List<Cliente> clientes = clienteService.findAll();
            return ResponseEntity.ok(clientes);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build(); // 500
        }
    }

    @GetMapping("/{clienteId}")
    public ResponseEntity<Cliente> getClienteById(@PathVariable Long clienteId) {
        try {
            Cliente cliente = clienteService.findById(clienteId);
            return ResponseEntity.ok(cliente);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build(); // 404
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build(); // 500
        }
    }

    @PostMapping("/create")
    public ResponseEntity<?> createCliente(@RequestBody Cliente cliente) {
        try {
            Cliente clienteCreado = clienteService.save(cliente);
            return ResponseEntity.status(HttpStatus.CREATED).body(clienteCreado); // 201
        } catch (IllegalStateException e) {
            ErrorResponse error = new ErrorResponse("Conflicto", e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).body(error); // 409
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build(); // 500
        }
    }

    @PutMapping("/{clienteId}")
    public ResponseEntity<Cliente> updateClienteById(@PathVariable Long clienteId, @RequestBody Cliente clienteActualizado) {
        try {
            Cliente cliente = clienteService.update(clienteId, clienteActualizado);
            return ResponseEntity.ok(cliente); // 200
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build(); // 404
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build(); // 500
        }
    }

    @DeleteMapping("/{clienteId}")
    public ResponseEntity<Void> deleteClienteById(@PathVariable Long clienteId) {
        try {
            clienteService.deleteById(clienteId);
            return ResponseEntity.noContent().build(); // 204
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build(); // 404
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build(); // 500
        }
    }

    @PostMapping("/asociar-productos")
    public ResponseEntity<?> asociarProductosACliente(@RequestBody AsociarProductoClienteDTO dto) {
        try {
            Cliente cliente = clienteService.asociarProductosACliente(dto);
            return ResponseEntity.ok(cliente); // 200
        } catch (IllegalStateException e) {
            ErrorResponse error = new ErrorResponse("Conflicto", e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).body(error); // 409
        } catch (IllegalArgumentException e) {
