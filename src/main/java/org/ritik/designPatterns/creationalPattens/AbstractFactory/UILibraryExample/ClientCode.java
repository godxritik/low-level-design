package org.ritik.designPatterns.creationalPattens.AbstractFactory.UILibraryExample;

public class ClientCode {
    public static void main(String[] args) {
        ComponentFactory factory = new WindowsComponentFactory();
        Application app = new Application(factory);
        app.renderUI();
    }

}
