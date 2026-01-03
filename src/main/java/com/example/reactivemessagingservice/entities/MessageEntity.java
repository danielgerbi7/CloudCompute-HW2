package com.example.reactivemessagingservice.entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.Date;
import java.util.Map;

@Document(collection = "MESSAGES")
public class MessageEntity {

    @Id private String id;
    private String target;
    private String sender;
    private String title;
    private Date publicationTimestamp;
    private Boolean urgent;
    private Map<String, Object> moreDetails;

    public MessageEntity() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTarget() {
        return target;
    }

    public void setTarget(String target) {
        this.target = target;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Date getPublicationTimestamp() {
        return publicationTimestamp;
    }

    public void setPublicationTimestamp(Date publicationTimestamp) {
        this.publicationTimestamp = publicationTimestamp;
    }

    public Boolean getUrgent() {
        return urgent;
    }

    public void setUrgent(Boolean urgent) {
        this.urgent = urgent;
    }

    public Map<String, Object> getMoreDetails() {
        return moreDetails;
    }

    public void setMoreDetails(Map<String, Object> moreDetails) {
        this.moreDetails = moreDetails;
    }

    @Override
    public String toString() {
        return "{" +
                "id:'" + id + '\'' +
                ", target:'" + target + '\'' +
                ", sender:'" + sender + '\'' +
                ", title:'" + title + '\'' +
                ", publicationTimestamp:'" + publicationTimestamp + '\'' +
                ", urgent:" + urgent +
                ", moreDetails:" + moreDetails +
                '}';
    }
}
