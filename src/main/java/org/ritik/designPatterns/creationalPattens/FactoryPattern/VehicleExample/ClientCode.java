package org.ritik.designPatterns.creationalPattens.FactoryPattern.VehicleExample;

public class ClientCode {
    public static void main(String[] args) {

        VehicleFactory factory = new CarFactory();
        Vehicle myCar = factory.createVehicle("BMW", "M5 competition");
        myCar.drive();

        factory = new TruckFactory();
        Vehicle myTruck = factory.createVehicle("BharatBenz", "T12000");
        myTruck.drive();

    }
}
