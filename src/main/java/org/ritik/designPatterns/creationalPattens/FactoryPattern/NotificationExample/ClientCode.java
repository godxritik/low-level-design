package org.ritik.designPatterns.creationalPattens.FactoryPattern.NotificationExample;

public class ClientCode {
    public static void main(String[] args) {
        NotificationFactory factory = new SmsNotificationFactory("Hello this is a dummy msg");
        Notification sms = factory.createNotification();
        sms.notifyUser();

        factory = new PushNotificationFactory("dummy push", "content goes here");
        Notification push = factory.createNotification();
        push.notifyUser();

    }
}
