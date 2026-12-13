/*
* File: Plant.java
* Author: Dóra Boglárka
* Copyright: 2026, Dóra Boglárka
* Group: Szoft II N
* Date: 2026-12-13
* Github: https://github.com/kalae1337/
* Licenc: MIT
*/

package com.example;

public class Plant {
    public int id ;
    public String name;
    
    @Override
    public String toString() {
        return "\n" + id + ", " + name ;
    }
    public Plant(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public Plant(String name) {
        this.name = name;
    }
    public Plant() {
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    
}
