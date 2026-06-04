package com.example.laba3.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "customer_order")
@Data
@NoArgsConstructor
public class Order {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String customerName;
    private LocalDateTime orderTime = LocalDateTime.now();
    private String comment;
    
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "order_id")
    private List<Drink> drinks = new ArrayList<>();
    
    public Order(String customerName, String comment) {
        this.customerName = customerName;
        this.comment = comment;
    }
    
    public void addDrink(Drink drink) {
        drinks.add(drink);
    }
    
    public int getDrinkCount() {
        return drinks.size();
    }
    
    public int getTotalPrice() {
        int total = 0;
        for (Drink drink : drinks) {
            if (drink instanceof Coffee) {
                total += 250;
            } else if (drink instanceof Tea) {
                total += 150;
            }
        }
        return total;
    }
    
    public String getFormattedOrderTime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        return orderTime.format(formatter);
    }
}