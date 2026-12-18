package org.ritik.designPatterns.creationalPattens.AbstractFactory.TestAutomationExample;


public class ClientCode {
    public static void main(String[] args) {
        AutomationFactory factory = new WebAutomationFactory();
        Driver driver = factory.createDriver();
        ElementLocator elementLocator = factory.createElementLocator();
        ScreenshotHandler screenshotHandler = factory.createScreenshotHandler();

        ApplicationTester tester = new ApplicationTester(factory);
        tester.setLocator("//button[@id='submit']");
        tester.setScreenshotFilename("loginForm.png");
        tester.test();

    }
}
