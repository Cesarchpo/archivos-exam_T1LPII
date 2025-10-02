package org.cibertec.app;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import org.cibertec.model.Inventario;

public class ListadoChicana {

    EntityManagerFactory factory;
    EntityManager em;

    public void listarInventarios() {
        factory = Persistence.createEntityManagerFactory("EjemploT1");
        em = factory.createEntityManager();
        em.getTransaction().begin();

        // JPQL: selecciona todos los inventarios
        TypedQuery<Inventario> q = em.createQuery("select i from Inventario i", Inventario.class);
        List<Inventario> res = q.getResultList();

        if (res.isEmpty()) {
            System.out.println("⚠️ No existen inventarios registrados.");
        } else {
            for (Inventario item : res) {
                System.out.println("Nro Inventario: " + item.getNroInventario()
                        + " | Fecha: " + item.getFecha()
                        + " | Producto: " + item.getProducto().getNomProd()
                        + " | Categoria: " + item.getProducto().getCategoria()
                        + " | Costo Ingreso: " + item.getCostoIngreso());
            }
        }

        em.getTransaction().commit();
        em.close();
        factory.close();
    }

    public static void main(String[] args) {
        ListadoChicana listado = new ListadoChicana();
        try {
            System.out.println("----- LISTADO DE INVENTARIOS -----");
            listado.listarInventarios();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
