package com.coderhouse.dao;

import com.coderhouse.models.Cliente;
import com.coderhouse.models.Producto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class DaoFactory {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void persistirCliente(Cliente cliente) {
        em.persist(cliente);
    }
    @Transactional
    public void persistirProducto(Producto producto) {
        em.persist(producto);
    }
}
