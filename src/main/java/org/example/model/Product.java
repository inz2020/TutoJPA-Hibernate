package org.example.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Double price;

    public Product(){}
    public Product(String name, Double price){
        this.name=name;
        this.price=price;
    }

    public Long getId() {
        return id;
    }

    public String getName(){
        return name;
    }
    public double  getPrice(){
        return price;
    }
    public void setName(String na){
        this.name=na;
    }
    public void setPrice(Double price){
        this.price=price;
    }
}
