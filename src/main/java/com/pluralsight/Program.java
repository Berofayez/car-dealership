package com.pluralsight;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Program {
    static void main() {
        Dealership dealership = new Dealership("abeer", "234", "413");
        ArrayList<Vehicle> arrayList = dealership.getAllVehicles();

        System.out.println(arrayList.get(2).getVehicleType());

    }
}
