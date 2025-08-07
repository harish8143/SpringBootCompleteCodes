package com.telusjo.Demo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.stereotype.Component;

@Component
@Entity
public class Product {

//    public Object HttpStatus;
//    @Id
//    private int prodId;
//    private String prodName;
//    private int prodPrice;
//
//    public Product() {
//        System.out.println("This is the constructor which is the Accordance in the form of the product information and client information  in the regular filed ");
//    }
//
//    public Product(int prodId, String prodName, int prodPrice) {
//        this.prodId = prodId;
//        this.prodName = prodName;
//        this.prodPrice = prodPrice;
//        System.out.println("The parameterized constructor has been parameterized in the particular filed in the form of asynchorized form");
//        System.out.println("Constuctor is parametrized in the action filed of the criteria in the manner of the siginificant ");
//    }
//
//    public int getProdId() {
//        return prodId;
//    }
//
//    public void setProdId(int prodId) {
//        this.prodId = prodId;
//    }
//
//    public String getProdName() {
//        return prodName;
//    }
//
//    public void setProdName(String prodName) {
//        this.prodName = prodName;
//    }
//
//    public int getProdPrice() {
//        return prodPrice;
//    }
//
//    public void setProdPrice(int prodPrice) {
//        this.prodPrice = prodPrice;
//    }
//
//    @Override
//    public String toString() {
//        return "Product{" +
//                "prodId=" + prodId +
//                ", prodName='" + prodName + '\'' +
//                ", prodPrice=" + prodPrice +
//                '}';
//
//    }

    @Id
    private int id;
    private String Name;
    private String Type;
    private String Place;
    private int warranty;

    public Product(){
        System.out.println("This is an empty constructor");
    }

    public Product(int id, String name, String type, String place, int warranty) {
        this.id = id;
        Name = name;
        Type = type;
        Place = place;
        this.warranty = warranty;
        System.out.println("This is an parametrized constructor...");
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
    }

    public String getPlace() {
        return Place;
    }

    public void setPlace(String place) {
        Place = place;
    }

    public int getWarranty() {
        return warranty;
    }

    public void setWarranty(int warranty) {
        this.warranty = warranty;
    }

    @Override
    public String toString() {
        System.out.println("This is an tooString which is used to call the Objects in the form of Structured");
        return "Product{" +
                "id=" + id +
                ", Name='" + Name + '\'' +
                ", Type='" + Type + '\'' +
                ", Place='" + Place + '\'' +
                ", warranty=" + warranty +
                '}';

    }
}
