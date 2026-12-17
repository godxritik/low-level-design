package org.ritik.designPatterns.creationalPattens.FactoryPattern.NotificationExample;

public class SmsNotification implements Notification{

    private final String messageContent;

    public SmsNotification(String messageContent) {
        this.messageContent = messageContent;
    }

    public String getMessageContent() {
        return messageContent;
    }

    @Override
    public String toString() {
        return "SmsNotification{" +
                "messageContent='" + messageContent + '\'' +
                '}';
    }

    @Override
    public void notifyUser(){
        System.out.printf("Sending SMS notification with message: %s \n", messageContent);
    }
}
