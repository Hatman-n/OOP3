package com.example.laba3.entity;

import jakarta.persistence.*;
import lombok.Data;//генерация геттеоров и сеттоеров

@Entity//говорит сохранять данные эттоо класса
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)//задает стратегию наследования — одна таблица для всех детей
@DiscriminatorColumn(name = "type", discriminatorType = DiscriminatorType.STRING)
@Data
public abstract class Drink {//абстрактный
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;
    
    @Column(insertable = false, updatable = false)
    protected String type;
    
    protected String size = "M";
    protected String temperature = "hot";
    protected String place = "in_cafe";
    
    public Drink() {}
    
    public Drink(String size, String temperature, String place) {
        this.size = size;
        this.temperature = temperature;
        this.place = place;
    }
    
    public abstract void prepare();
    public abstract String getCupType();
    public abstract String getInfo();
    
    protected String getSizeName() {
        switch (size) {
            case "S": return "Маленький";
            case "M": return "Средний";
            case "L": return "Большой";
            default: return size;
        }
    }
    
    protected String getTemperatureName() {
        switch (temperature) {
            case "hot": return "Горячий";
            case "warm": return "Теплый";
            case "cold": return "Холодный";
            default: return temperature;
        }
    }
    
    protected String getPlaceName() {
        switch (place) {
            case "in_cafe": return "В кафе";
            case "to_go": return "С собой";
            default: return place;
        }
    }
}