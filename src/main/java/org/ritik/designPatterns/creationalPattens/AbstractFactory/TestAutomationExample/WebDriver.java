package org.ritik.designPatterns.creationalPattens.AbstractFactory.TestAutomationExample;

public class WebDriver implements Driver{

    @Override
    public void startSession(){
        System.out.println("Starting Web Driver session");
    }

    @Override
    public void stopSession(){
        System.out.println("Stopping Web Drive session");
    }
}
