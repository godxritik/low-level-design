package org.ritik.designPatterns.creationalPattens.AbstractFactory.TestAutomationExample;

public class IosScreenshotHandler implements ScreenshotHandler{
    @Override
    public void captureScreenshot(String filename) {
        System.out.println("Capturing screenshot using iOS Screenshot Handler as filename : " + filename);
    }
}
