package org.ritik.designPatterns.creationalPattens.AbstractFactory.TestAutomationExample;

public class AndroidDriver implements Driver{

    @Override
    public void startSession() {
        System.out.println("Starting Android Driver session");
    }

    @Override
    public void stopSession() {
        System.out.println("Stopping Android Driver session");
    }

}
