package org.ritik.designPatterns.creationalPattens.AbstractFactory.TestAutomationExample;

public class ApplicationTester {
    private final Driver driver;
    private final ElementLocator elementLocator;
    private final ScreenshotHandler screenshotHandler;
    private String locator;
    private String screenshotFilename;

    public ApplicationTester(AutomationFactory factory) {
        this.driver = factory.createDriver();
        this.elementLocator = factory.createElementLocator();
        this.screenshotHandler = factory.createScreenshotHandler();
    }

    public void setLocator(String locator){
        this.locator = locator;
    }

    public void setScreenshotFilename(String screenshotFilename){
        this.screenshotFilename = screenshotFilename;
    }

    public void test(){
        driver.startSession();
        elementLocator.locateElement(locator);
        screenshotHandler.captureScreenshot(screenshotFilename);
        driver.stopSession();
    }

}
