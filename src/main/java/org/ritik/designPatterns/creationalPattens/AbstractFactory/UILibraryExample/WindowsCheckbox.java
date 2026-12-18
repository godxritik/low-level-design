package org.ritik.designPatterns.creationalPattens.AbstractFactory.UILibraryExample;

public class WindowsCheckbox implements Checkbox{
    @Override
    public void render(){
        System.out.println("rendering a windows checkbox");
    }
}
