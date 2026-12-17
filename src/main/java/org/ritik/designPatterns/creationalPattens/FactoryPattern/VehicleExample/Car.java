package org.ritik.designPatterns.creationalPattens.FactoryPattern.VehicleExample;

public class Car implements Vehicle{

    private String company;
    private String model;

    public Car(String company, String model) {
        this.company = company;
        this.model = model;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public String toString() {
        return "Car{" +
                "company='" + company + '\'' +
                ", model='" + model + '\'' +
                '}';
    }

    @Override
    public void drive(){
        System.out.printf("Driving a %s %s \n", company,model);
    }


}
