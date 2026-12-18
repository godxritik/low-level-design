package org.ritik.designPatterns.creationalPattens.AbstractFactory.TestAutomationExample;

public class IosAutomationFactory implements AutomationFactory{
    @Override
    public Driver createDriver() {
        return new IosDriver();
    }

    @Override
    public ElementLocator createElementLocator() {
        return new IosElementLocator();
    }

    @Override
    public ScreenshotHandler createScreenshotHandler() {
        return new IosScreenshotHandler();
    }
}
