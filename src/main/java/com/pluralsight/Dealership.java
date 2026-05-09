package com.pluralsight;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

public class Dealership {
    private String name;
    private String address;
    private String phone;
    private ArrayList<Vehicle> inventory;

    public Dealership(String name, String address, String phone) {
        this.name = name;
        this.address = address;
        this.phone = phone;
        inventory = new ArrayList<>();
    }

    public ArrayList<Vehicle> getVehiclesByPrice(double min, double max){
        return null;
    }

    public ArrayList<Vehicle> getVehiclesByMakeModel(String make, String model){
        return null;
    }

    public ArrayList<Vehicle> getVehiclesByYear(double min, double max){
        return null;
    }

    public ArrayList<Vehicle> getVehiclesByColor(String color){
        return null;
    }

    public ArrayList<Vehicle> getVehiclesByMileage(double min, double max){
        return null;
    }

    public ArrayList<Vehicle> getVehiclesByType(String vehicleType){
        return null;
    }

    public ArrayList<Vehicle> getAllVehicles(){
        try {
            FileReader fileReader = new FileReader("data/inventory.csv");
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            String input;

            bufferedReader.readLine();

            while ((input = bufferedReader.readLine()) != null){
                Vehicle vehicle = getVehicle(input);

                inventory.add(vehicle);
            }
            bufferedReader.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return inventory;
    }

    private static Vehicle getVehicle(String input) {
        String[] parts = input.split("\\|");
        int vin = Integer.parseInt(parts[0]);
        int year = Integer.parseInt(parts[1]);
        String make = parts[2];
        String model = parts[3];
        String vehicleType = parts[4];
        String color = parts[5];
        int odometer = Integer.parseInt(parts[6]);
        double price = Double.parseDouble(parts[7]);

        Vehicle vehicle = new Vehicle(vin, year, make, model, vehicleType, color, odometer, price);
        return vehicle;
    }

    public void addVehicle(Vehicle vehicle){
        try {
            FileWriter fileWriter = new FileWriter("data/inventory.csv", true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            bufferedWriter.write(vehicle.toCsv());

            bufferedWriter.close();
        }
        catch (Exception ex){
            System.out.println("error");

        }

    }

    public void removeVehicle(Vehicle vehicle){

    }




}
