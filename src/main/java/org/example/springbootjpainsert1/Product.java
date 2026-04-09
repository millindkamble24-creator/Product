package org.example.springbootjpainsert1;

import jakarta.persistence.*;

@Entity
@Table(name="product")
public class Product {
    public Product(){}

    @Id
    private int productId;

    private String productName;

    //Getters & Setters

    public int getProductId(){
        return productId;
    }
    public void setProductId(int productId){
        this.productId=productId;
    }
    public String getName(){
        return productName;
    }
    public void setProductName(String productName){
        this.productName=productName;
    }
}
