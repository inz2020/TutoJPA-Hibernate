package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import org.example.model.Product;

import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {
            EntityManagerFactory entityManagerFactory= Persistence.createEntityManagerFactory("myPersistenceUnit");
            EntityManager entityManager=entityManagerFactory.createEntityManager();

            //create
            List<Product> products= Arrays.asList(
                    new Product("Laptop", 800.0),
                    new Product("Smartphone", 500.0),
                    new Product("Tablet", 300.0),
                    new Product("Headphones", 100.0)

            );
       /*     entityManager.getTransaction().begin();
            for (Product product:products){
                entityManager.persist(product);
            }*/

            //entityManager.getTransaction().commit();

            //Read
            Product selectProduct=entityManager.find(Product.class, 1L);
            System.out.println(" Retrieve first product:" + selectProduct.getName());

            //Update
            entityManager.getTransaction().begin();
            selectProduct.setPrice(1600.0);
            entityManager.getTransaction().commit();
            TypedQuery<Product> query= entityManager.createQuery(
                    "SELECT p from Product p", Product.class
            );
            List <Product> allProducts=query.getResultList();

            //Afficher result
            for (Product p: allProducts){
                System.out.println("ID: "+p.getId() + " Name: "+p.getName() + " Price: "+p.getPrice() );
            }

            //Delete
           entityManager.getTransaction().begin();
            Product findP=entityManager.find(Product.class,6L);
            System.out.println("findP "+ findP.getName());
            /* if(findP !=null){
                entityManager.remove(findP);
            }
            else{
                System.out.println("Produit introuvable, suppression impossible");
            }

            entityManager.getTransaction().commit();*/

            entityManager.close();
            entityManagerFactory.close();
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}