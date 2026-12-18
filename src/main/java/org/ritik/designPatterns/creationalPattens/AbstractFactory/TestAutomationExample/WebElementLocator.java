package org.ritik.designPatterns.creationalPattens.AbstractFactory.TestAutomationExample;

public class WebElementLocator implements ElementLocator{
    @Override
    public void locateElement(String locator) {
        System.out.println("Locating element using Web Element Locator: " + locator);
    }
}
