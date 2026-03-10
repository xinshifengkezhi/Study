package org.example;
import java.io.Serializable;
import java.time.LocalDateTime;

public class Message {
    private static final long serialVersionUID = 1L;

    private String content;
    private String sender;
    private LocalDateTime timestamp;
    private String windowId;

    public Message(String content, String sender, String windowId){
        this.content = content;
        this.sender = sender;
        this.timestamp = LocalDateTime.now();
        this.windowId = windowId;
    }


    public String getContent() {
        return content;
    }

    public String getSender() {
        return sender;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getWindowId() {
        return windowId;
    }

    @Override
    public String toString() {
        return "Message{" +
                "content='" + content + '\'' +
                ", sender='" + sender + '\'' +
                ", timestamp=" + timestamp +
                ", windowId='" + windowId + '\'' +
                '}';
    }
}
