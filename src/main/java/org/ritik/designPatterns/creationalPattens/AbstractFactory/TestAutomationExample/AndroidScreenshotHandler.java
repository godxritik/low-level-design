package org.ritik.designPatterns.creationalPattens.AbstractFactory.TestAutomationExample;

public class AndroidScreenshotHandler implements ScreenshotHandler{
    @Override
    public void captureScreenshot(String filename) {
        System.out.println("Capturing screenshot using Android Screenshot Handler as filename : " + filename);
    }
}
