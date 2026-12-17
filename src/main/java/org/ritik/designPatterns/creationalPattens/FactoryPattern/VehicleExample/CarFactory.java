package org.ritik.designPatterns.creationalPattens.FactoryPattern.VehicleExample;

public class CarFactory implements VehicleFactory{
    @Override
    public Vehicle createVehicle(String company, String model){
        return new Car(company, model);
    }
}
