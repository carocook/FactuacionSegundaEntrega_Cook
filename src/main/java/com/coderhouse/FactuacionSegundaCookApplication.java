package com.coderhouse;

import com.coderhouse.dao.DaoFactory;
import com.coderhouse.models.Cliente;
import com.coderhouse.models.Producto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class FactuacionPrimeraEntregaCookApplication implements CommandLineRunner {

    @Autowired
    private DaoFactory dao;

    public static void main(String[] args) {

        SpringApplication.run(FactuacionPrimeraEntregaCookApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        try {
            Producto producto1 = new Producto("Collar", "COD001", 10, 2500);
            Producto producto2 = new Producto("Aros", "COD002", 15, 1800);
            Producto producto3 = new Producto("Pulsera", "COD003", 8, 2200);
            Producto producto4 = new Producto("Anillo", "COD004", 20, 1200);
            Producto producto5 = new Producto("Tobillera", "COD005", 12, 2600);

            Cliente cliente1 = new Cliente("Carolina", "Cook", 34248027);
            Cliente cliente2 = new Cliente("Lorena", "Perez", 25123456);
            Cliente cliente3 = new Cliente("Vanesa", "Menichetti", 30240147);
            Cliente cliente4 = new Cliente("Paula", "Rodriguez", 36798837);
            Cliente cliente5 = new Cliente("Ailen", "Lopez", 31247987);


            dao.persistirCliente(cliente1);
            dao.persistirCliente(cliente2);
            dao.persistirCliente(cliente3);
            dao.persistirCliente(cliente4);
            dao.persistirCliente(cliente5);

            dao.persistirProducto(producto1);
            dao.persistirProducto(producto2);
            dao.persistirProducto(producto3);
            dao.persistirProducto(producto4);
            dao.persistirProducto(producto5);

        } catch (Exception err) {
            err.getMessage();
        }
    }
}
