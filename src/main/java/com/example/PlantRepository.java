package com.example;

import java.util.ArrayList;
import java.util.List;

import hu.szit.resclient.ResClient;
import hu.szit.resclient.ResConvert;


public class PlantRepository implements Repository {
    private static final String URL = "http://localhost:8000/api/herbs";

    @Override
    public List<Plant> getAllPlants() {
        ResClient client = new ResClient();
        String json = client.get(URL);

        PlantResponse response = ResConvert.toObject(json, PlantResponse.class);
        if(response.success){return response.data;}
        return new ArrayList<>();
    }
    
}
