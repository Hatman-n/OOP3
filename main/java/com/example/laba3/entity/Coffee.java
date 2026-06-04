package com.example.laba3.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("coffee")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class Coffee extends Drink {
    
    @ManyToOne //много кофе могут использовать одно молоко
    @JoinColumn(name = "milk_id")
    private Milk milk;
    
    @ManyToOne
    @JoinColumn(name = "espresso_id")
    private Espresso espresso;
    
    @ManyToOne
    @JoinColumn(name = "syrup_id")
    private Syrup syrup;
    
    public Coffee(String size, String temperature, String place, 
                  Milk milk, Espresso espresso, Syrup syrup) {
        super(size, temperature, place);
        this.type = "coffee";
        this.milk = milk;
        this.espresso = espresso;
        this.syrup = syrup;
    }
    
    public Coffee(Coffee other) {
        super(other.size, other.temperature, other.place);
        this.type = "coffee";
        this.milk = other.milk;
        this.espresso = other.espresso;
        this.syrup = other.syrup;
    }
    
    public String getMilkType() {
        return milk != null ? milk.getName() : "none";
    }
    
    public String getEspressoType() {
        return espresso != null ? espresso.getName() : "single";
    }
    
    public String getSyrupType() {
        return syrup != null ? syrup.getName() : "none";
    }
    
    public String prepareMilk() {
        String milkName = getMilkType();
        if (milkName.equals("none")) return "Молоко не добавлено";
        if (temperature.equals("cold")) 
            return String.format("Добавляем холодное %s молоко", milkName);
        return String.format("Вспениваем %s молоко", milkName);
    }
    
    @Override //Обязательство
    public void prepare() {
        System.out.println("Готовим кофе...");
        System.out.println(getCupType());
        System.out.println(prepareMilk());
    }
    
    @Override
    public String getCupType() {
        if (place.equals("to_go")) return "Бумажный стаканчик (с собой)";
        if (temperature.equals("hot")) return "Керамическая кружка для горячего кофе";
        return "Стеклянный стакан для холодного кофе";
    }
    
    @Override
    public String getInfo() {
        StringBuilder info = new StringBuilder();
        info.append("Тип: Кофе\n");
        info.append("Размер: ").append(getSizeName()).append("\n");
        info.append("Температура: ").append(getTemperatureName()).append("\n");
        info.append("Место: ").append(getPlaceName()).append("\n");
        info.append("Молоко: ").append(getMilkType().equals("none") ? "Нет" : getMilkType()).append("\n");
        info.append("Эспрессо: ").append(getEspressoType()).append("\n");
        info.append("Сироп: ").append(getSyrupType().equals("none") ? "Нет" : getSyrupType()).append("\n");
        info.append("Кружка: ").append(getCupType()).append("\n");
        return info.toString();
    }
}