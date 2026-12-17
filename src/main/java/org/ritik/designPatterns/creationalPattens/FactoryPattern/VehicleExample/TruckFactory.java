package org.ritik.designPatterns.creationalPattens.FactoryPattern.VehicleExample;

public class TruckFactory implements VehicleFactory{

    @Override
    public Vehicle createVehicle(String company, String model){
        return new Truck(company, model);
    }
}
