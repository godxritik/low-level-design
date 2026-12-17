package org.ritik.designPatterns.creationalPattens.FactoryPattern.NotificationExample;

public class PushNotificationFactory implements NotificationFactory{

    private final String notificationTitle;
    private final String content;

    public PushNotificationFactory(String notificationTitle, String content){
        this.notificationTitle = notificationTitle;
        this.content = content;
    }

    @Override
    public Notification createNotification() {
        return  new PushNotification(notificationTitle, content);
    }
}
