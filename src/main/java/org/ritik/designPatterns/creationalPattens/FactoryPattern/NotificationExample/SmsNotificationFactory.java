package org.ritik.designPatterns.creationalPattens.FactoryPattern.NotificationExample;

public class SmsNotificationFactory implements NotificationFactory{

    private final String messageContent;

    public SmsNotificationFactory(String messageContent){
        this.messageContent = messageContent;
    }

    @Override
    public Notification createNotification() {
        return new SmsNotification(messageContent);
    }
}
