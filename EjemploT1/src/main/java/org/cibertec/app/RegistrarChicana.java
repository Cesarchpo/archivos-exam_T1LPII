package org.cibertec.app;

import java.time.LocalDateTime;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import org.cibertec.model.Inventario;
import org.cibertec.model.Producto;

public class RegistrarChicana {
	
	EntityManagerFactory factory;
    EntityManager em;

    public void registrarInventario(Inventario inv) throws Exception {
        factory = Persistence.createEntityManagerFactory("EjemploT1"); // Debe coincidir con persistence.xml
        em = factory.createEntityManager();

        try {
            em.getTransaction().begin();
            em.persist(inv);
            em.getTransaction().commit();
            System.out.println("✅ Inventario registrado correctamente");
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("❌ Error al registrar inventario: " + e.getMessage());
            throw e;
        } finally {
            em.close();
            factory.close();
        }
    }

    public static void main(String[] args) {
        RegistrarChicana reg = new RegistrarChicana();

        try {
            // 🔹 Simulación de datos de entrada (podrías pedirlos por argumentos args[])
            int idProducto = 1;       // Debe existir en BD
            double costoIngreso = 10.50;
            LocalDateTime fecha = LocalDateTime.now();

            // Buscar producto existente
            EntityManagerFactory factory = Persistence.createEntityManagerFactory("EjemploT1");
            EntityManager em = factory.createEntityManager();
            Producto prod = em.find(Producto.class, idProducto);

            if (prod == null) {
                System.out.println("❌ Error: El producto con ID " + idProducto + " no existe.");
                em.close();
                factory.close();
                return;
            }

            // Crear inventario
            Inventario inv = new Inventario();
            inv.setProducto(prod);
            inv.setCostoIngreso(costoIngreso);
            inv.setFecha(fecha);

            // Registrar en BD
            reg.registrarInventario(inv);

            // Mostrar datos en consola
            System.out.println("Producto: " + prod.getNomProd());
            System.out.println("Costo ingreso: " + costoIngreso);
            System.out.println("Fecha: " + fecha);

            em.close();
            factory.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	

}
