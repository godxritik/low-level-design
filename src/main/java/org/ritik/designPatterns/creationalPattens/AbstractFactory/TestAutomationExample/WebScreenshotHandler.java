package org.ritik.designPatterns.creationalPattens.AbstractFactory.TestAutomationExample;

public class WebScreenshotHandler implements ScreenshotHandler{
    @Override
    public void captureScreenshot(String filename) {
        System.out.println("Capturing screenshot using Web Screenshot Handler as filename : " + filename);
    }
}
