package com.coderhouse.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.coderhouse.models.Factura;
import com.coderhouse.responses.ErrorResponse;
import com.coderhouse.services.FacturaService;

@RestController
@RequestMapping("/api/facturas")
public class FacturaController {

    @Autowired
    private FacturaService svc;

    @GetMapping
    public ResponseEntity<List<Factura>> getAllFacturas() {
        try {
            List<Factura> facturas = svc.findAll();
            return ResponseEntity.ok(facturas); // 200
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build(); // 500
        }
    }

    @GetMapping("/{facturaId}")
    public ResponseEntity<Factura> getFacturaById(@PathVariable Long facturaId) {
        try {
            Factura factura = svc.findById(facturaId);
            return ResponseEntity.ok(factura); // 200
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build(); // 404
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build(); // 500
        }
    }

    @PostMapping("/create")
    public ResponseEntity<?> createFactura(@RequestBody Factura factura) {
        try {
            Factura facturaCreada = svc.save(factura);
            return ResponseEntity.status(HttpStatus.CREATED).body(facturaCreada); // 201
        } catch (IllegalStateException e) {
            ErrorResponse error = new ErrorResponse("Conflicto", e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).body(error); // 409
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build(); // 500
        }
    }

    @PutMapping("/{facturaId}")
    public ResponseEntity<Factura> updateFacturaById(
            @PathVariable Long facturaId,
            @RequestBody Factura facturaActualizada) {
        try {
            Factura factura = svc.update(facturaId, facturaActualizada);
            return ResponseEntity.ok(factura); // 200
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build(); // 404
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build(); // 500
        }
    }

    @DeleteMapping("/{facturaId}")
    public ResponseEntity<Void> deleteFacturaById(@PathVariable Long facturaId) {
        try {
            svc.deleteById(facturaId);
            return ResponseEntity.noContent().build(); // 204
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build(); // 404
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build(); // 500
        }
    }
}
