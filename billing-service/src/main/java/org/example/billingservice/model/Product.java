package org.example.billingservice.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Product {
    private String id;
    private String name;
    private int price;
    private int quantity;
}
