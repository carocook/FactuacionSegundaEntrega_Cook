package com.coderhouse.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coderhouse.interfaces.CRUDInterface;
import com.coderhouse.models.Cliente;
import com.coderhouse.models.Factura;
import com.coderhouse.repositories.ClienteRepository;
import com.coderhouse.repositories.FacturaRepository;
import com.coderhouse.dto.AsignacionDeFacturaAClienteDTO;

import jakarta.transaction.Transactional;

@Service
public class FacturaService implements CRUDInterface<Factura, Long> {

    private final String message = "Factura no encontrada";
    private final String messageCliente = "Cliente no encontrado";

    @Autowired
    private FacturaRepository repo;

    @Autowired
    private ClienteRepository clienteRepo;

    @Override
    public List<Factura> findAll() {
        return repo.findAll();
    }

    @Override
    public Factura findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(message));
    }

    @Override
    public Factura save(Factura facturaNueva) {
        if (facturaNueva.getNumero() != null && repo.existsByNumero(facturaNueva.getNumero())) {
            throw new IllegalStateException("Ya existe una factura con este número");
        }
        return repo.save(facturaNueva);
    }

    @Override
    @Transactional
    public Factura update(Long id, Factura facturaActualizada) {
        Factura factura = findById(id);

        if (facturaActualizada.getNumero() != null && !facturaActualizada.getNumero().isEmpty()) {
            factura.setNumero(facturaActualizada.getNumero());
        }

        if (facturaActualizada.getTotal() > 0) {
            factura.setTotal(facturaActualizada.getTotal());
        }

        if (facturaActualizada.getFechaEmision() != null) {
            factura.setFechaEmision(facturaActualizada.getFechaEmision());
        }

        return repo.save(factura);
    }

    @Override
    public void deleteById(Long id) {
        if (!repo.existsById(id)) {
            throw new IllegalArgumentException(message);
        }
        repo.deleteById(id);
    }

    @Transactional
    public Factura asignarFacturaACliente(AsignacionDeFacturaAClienteDTO dto) {
        Factura factura = findById(dto.getFacturaId());
        Cliente cliente = clienteRepo.findById(dto.getClienteId())
                .orElseThrow(() -> new IllegalArgumentException(messageCliente));

        factura.setCliente(cliente);

        return repo.save(factura);
    }
}
