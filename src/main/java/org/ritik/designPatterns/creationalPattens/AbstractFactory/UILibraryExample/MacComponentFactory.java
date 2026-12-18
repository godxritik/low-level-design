package org.ritik.designPatterns.creationalPattens.AbstractFactory.UILibraryExample;

public class MacComponentFactory implements ComponentFactory{
    @Override
    public Button createButton(){
        return new MacButton();
    }

    @Override
    public Checkbox createCheckbox(){
        return new MacCheckbox();
    }
}
