package org.ritik.designPatterns.creationalPattens.FactoryPattern.NotificationExample;

public class PushNotification implements Notification{
    private final String notificationTitle;
    private final String content;

    public PushNotification(String notificationTitle, String content){
        this.notificationTitle = notificationTitle;
        this.content = content;
    }

    public String getNotificationTitle() {
        return notificationTitle;
    }

    public String getContent() {
        return content;
    }

    @Override
    public String toString() {
        return "PushNotification{" +
                "notificationTitle='" + notificationTitle + '\'' +
                ", content='" + content + '\'' +
                '}';
    }

    @Override
    public void notifyUser(){
        System.out.printf("Sending Push notification with title: %s and content: %s \n", notificationTitle, content);
    }

}
