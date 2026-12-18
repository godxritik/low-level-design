package org.ritik.designPatterns.creationalPattens.AbstractFactory.TestAutomationExample;

public class IosDriver implements Driver{
    @Override
    public void startSession() {
        System.out.println("Starting Ios Driver session");
    }

    @Override
    public void stopSession() {
        System.out.println("Stopping Ios Driver session");

    }
}
