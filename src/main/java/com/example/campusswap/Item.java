package com.example.campusswap;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Item {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private String category;
    private String condition;
    private double price;
    public Item(String name, String description, double price,
                String category, String condition) {
        this.name = name;
        this.description = description;
        this.category = category;
        this.condition = condition;
        this.price = price;
    }
    public Item(){
    }

    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id=id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name=name;
    }

    public String getDescription(){
        return description;
    }

    public void setDescription(String description){
        this.description=description;
    }

    public String getCategory(){
        return category;
    }

    public void setCategory(String category){
        this.category=category;
    }

    public String getCondition(){
        return condition;
    }

    public void setCondition(String condition){
        this.condition=condition;
    }
    public double getPrice(){
        return price;
    }

    public void setPrice(double price){
        this.price=price;
    }
}
