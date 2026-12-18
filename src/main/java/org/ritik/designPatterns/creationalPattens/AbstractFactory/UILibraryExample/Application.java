package org.ritik.designPatterns.creationalPattens.AbstractFactory.UILibraryExample;

public class Application {
    private final Button button;
    private final Checkbox checkbox;

    public Application(ComponentFactory factory){
        this.button = factory.createButton();
        this.checkbox = factory.createCheckbox();
    }

    public void renderUI(){
        button.render();
        checkbox.render();
    }

}
