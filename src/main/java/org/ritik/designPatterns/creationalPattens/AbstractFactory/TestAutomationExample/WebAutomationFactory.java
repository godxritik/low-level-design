package org.ritik.designPatterns.creationalPattens.AbstractFactory.TestAutomationExample;

public class WebAutomationFactory implements AutomationFactory{
    @Override
    public Driver createDriver() {
        return new WebDriver();
    }

    @Override
    public ElementLocator createElementLocator() {
        return new WebElementLocator();
    }

    @Override
    public ScreenshotHandler createScreenshotHandler() {
        return new WebScreenshotHandler();
    }
}
