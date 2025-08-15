package com.example.SimpleWebApp.Model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Entity
@NoArgsConstructor
public class Product{
    //public int getProductById;
    @Id
    private int ProdId;
    private String ProdName;
    private int ProdPrice;

    public int getProdId() {
        return ProdId;
    }

    public void setProdId(int prodId) {
        ProdId = prodId;
    }

    public String getProdName() {
        return ProdName;
    }

    public void setProdName(String prodName) {
        ProdName = prodName;
    }

    public int getProdPrice() {
        return ProdPrice;
    }

    public void setProdPrice(int prodPrice) {
        ProdPrice = prodPrice;
    }
}
