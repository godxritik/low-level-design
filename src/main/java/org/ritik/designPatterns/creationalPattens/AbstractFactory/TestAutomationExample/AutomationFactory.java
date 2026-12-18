package org.ritik.designPatterns.creationalPattens.AbstractFactory.TestAutomationExample;

public interface AutomationFactory {
    Driver createDriver();
    ElementLocator createElementLocator();
    ScreenshotHandler createScreenshotHandler();
}
