package org.ritik.designPatterns.creationalPattens.FactoryPattern.VehicleExample;

public interface VehicleFactory {
    Vehicle createVehicle(String company, String model);
}
