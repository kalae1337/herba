package com.example;

import java.util.List;

import hu.szit.resclient.ResClient;


public class PlantRepository implements Repository {
    private static final String URL = "http://localhost:8000/api/herbs"

    @Override
    public List<Plant> getAllPlants() {
        ResClient client = new ResClient();
        String json = client.get(URL);
    }
    
}
