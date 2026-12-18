package org.ritik.designPatterns.creationalPattens.AbstractFactory.TestAutomationExample;

public class IosElementLocator implements ElementLocator{
    @Override
    public void locateElement(String locator) {
        System.out.println("Locating element using iOS Element Locator: " + locator);
    }
}
