package org.ritik.designPatterns.creationalPattens.AbstractFactory.UILibraryExample;

public class WindowsComponentFactory implements ComponentFactory{
    @Override
    public Button createButton(){
        return new WindowsButton();
    }

    @Override
    public Checkbox createCheckbox(){
        return new WindowsCheckbox();
    }
}
