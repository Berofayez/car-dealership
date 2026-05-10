package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

import static com.pluralsight.Dealership.getVehicle;

public class DealershipFileManager {
    ArrayList<Vehicle> inventory = new ArrayList<>();
    public Dealership getDealership(){
        try{
            FileReader fileReader = new FileReader("data/inventory.csv");
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            String input = bufferedReader.readLine();
            String[] parts = input.split("\\|");
            String name = parts[0];
            String address = parts[1];
            String number = parts[2];

            while ((input = bufferedReader.readLine()) != null){
                Vehicle vehicle = getVehicle(input);

                inventory.add(vehicle);
            }
            bufferedReader.close();
            return new Dealership(name, address, number);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public void saveDealership(Dealership dealership){

    }
}
