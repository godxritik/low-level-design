package org.ritik.designPatterns.creationalPattens.AbstractFactory.TestAutomationExample;

public class AndroidAutomationFactory implements AutomationFactory{
    @Override
    public Driver createDriver() {
        return new AndroidDriver();
    }

    @Override
    public ElementLocator createElementLocator() {
        return new AndroidElementLocator();
    }

    @Override
    public ScreenshotHandler createScreenshotHandler() {
        return new AndroidScreenshotHandler();
    }
}
