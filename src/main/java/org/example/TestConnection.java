package org.example;
import java.sql.Connection;
import java.sql.DriverManager;
class TestConnection {

        public static void main(String[] args) {
            try {
                Connection conn = DriverManager.getConnection(
                        "jdbc:postgresql://localhost:5432/product_db",
                "postgres",
                "post%17"
                );
                System.out.println("Connexion OK !");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
