package org.ritik.designPatterns.creationalPattens.AbstractFactory.UILibraryExample;

public class MacButton implements Button{
    @Override
    public void render(){
        System.out.println("Rendering a Mac OS button");
    }
}
