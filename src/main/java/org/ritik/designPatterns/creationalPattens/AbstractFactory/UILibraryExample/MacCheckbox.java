package org.ritik.designPatterns.creationalPattens.AbstractFactory.UILibraryExample;

public class MacCheckbox implements Checkbox{
    @Override
    public void render(){
        System.out.println("Rendering the Mac OS checkbox");
    }
}
