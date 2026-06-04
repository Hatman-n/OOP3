package com.example.laba3.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("tea")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class Tea extends Drink {
    
    @ManyToOne
    @JoinColumn(name = "tea_type_id")
    private TeaType teaType;
    
    @ManyToOne
    @JoinColumn(name = "milk_id")
    private Milk milk;
    
    @ManyToOne
    @JoinColumn(name = "strength_id")
    private Strength strength;
    
    public Tea(String size, String temperature, String place,
               TeaType teaType, Milk milk, Strength strength) {
        super(size, temperature, place);
        this.type = "tea";
        this.teaType = teaType;
        this.milk = milk;
        this.strength = strength;
    }
    
    public Tea(Tea other) {
        super(other.size, other.temperature, other.place);
        this.type = "tea";
        this.teaType = other.teaType;
        this.milk = other.milk;
        this.strength = other.strength;
    }
    
    public String getTeaTypeName() {
        return teaType != null ? teaType.getName() : "black";
    }
    
    public String getMilkType() {
        return milk != null ? milk.getName() : "none";
    }
    
    public String getStrengthName() {
        return strength != null ? strength.getName() : "normal";
    }
    
    public String addMilk() {
        String milkName = getMilkType();
        if (milkName.equals("none")) return "Молоко не добавлено";
        if (temperature.equals("cold")) 
            return String.format("Добавляем холодное %s молоко в чай", milkName);
        return String.format("Добавляем теплое %s молоко в чай", milkName);
    }
    
    @Override
    public void prepare() {
        System.out.println("Готовим чай...");
        System.out.println(getCupType());
        System.out.println(addMilk());
    }
    
    @Override
    public String getCupType() {
        if (place.equals("to_go")) return "Бумажный стакан для чая";
        return "Кружка из глины";
    }
    
    @Override
    public String getInfo() {
        StringBuilder info = new StringBuilder();
        info.append("Тип: Чай\n");
        info.append("Размер: ").append(getSizeName()).append("\n");
        info.append("Температура: ").append(getTemperatureName()).append("\n");
        info.append("Место: ").append(getPlaceName()).append("\n");
        info.append("Тип чая: ").append(getTeaTypeName()).append("\n");
        info.append("Молоко: ").append(getMilkType().equals("none") ? "Нет" : getMilkType()).append("\n");
        info.append("Крепость: ").append(getStrengthName()).append("\n");
        info.append("Кружка: ").append(getCupType()).append("\n");
        return info.toString();
    }
}