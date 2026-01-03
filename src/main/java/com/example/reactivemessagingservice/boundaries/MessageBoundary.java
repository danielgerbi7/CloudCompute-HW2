package com.example.reactivemessagingservice.boundaries;

import com.example.reactivemessagingservice.entities.MessageEntity;

import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class MessageBoundary {

    private String id;
    private String target;
    private String sender;
    private String title;
    private OffsetDateTime publicationTimestamp;
    private Boolean urgent;
    private Map<String, Object> moreDetails;

    public MessageBoundary() {
    }

    public MessageBoundary(MessageEntity entity){
        this.setId(entity.getId());
        this.setTarget(entity.getTarget());
        this.setSender(entity.getSender());
        this.setTitle(entity.getTitle());
        this.setUrgent(entity.getUrgent());
        if (entity.getPublicationTimestamp() != null) {
            this.publicationTimestamp =
                    entity.getPublicationTimestamp()
                            .toInstant()
                            .atOffset(ZoneId.systemDefault().getRules().getOffset(entity.getPublicationTimestamp().toInstant()));
        }

        if (entity.getMoreDetails() == null) {
            this.setMoreDetails(new HashMap<>());
        } else {
            this.setMoreDetails(entity.getMoreDetails());
        }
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

    public OffsetDateTime getPublicationTimestamp() {
        return publicationTimestamp;
    }

    public void setPublicationTimestamp(OffsetDateTime publicationTimestamp) {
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

    public MessageEntity toEntity() {
        MessageEntity rv = new MessageEntity();

        rv.setId(this.getId());
        rv.setTarget(this.getTarget());
        rv.setSender(this.getSender());
        rv.setTitle(this.getTitle());
        if (this.publicationTimestamp != null) {
            rv.setPublicationTimestamp(
                    Date.from(this.publicationTimestamp.toInstant())
            );
            rv.setUrgent(this.getUrgent());
        }
        if (this.getMoreDetails() == null) {
            rv.setMoreDetails(new HashMap<>());
        } else {
            rv.setMoreDetails(this.getMoreDetails());
        }

        return rv;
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
