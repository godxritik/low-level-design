package org.ritik.designPatterns.creationalPattens.AbstractFactory.TestAutomationExample;

public class AndroidElementLocator implements ElementLocator{
    @Override
    public void locateElement(String locator) {
        System.out.println("Locating element using Android Element Locator: " + locator);
    }
}
