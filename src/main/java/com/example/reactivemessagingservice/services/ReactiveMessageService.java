package com.example.reactivemessagingservice.services;

import com.example.reactivemessagingservice.boundaries.MessageBoundary;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ReactiveMessageService {
    public Mono<MessageBoundary> createMessage(MessageBoundary input);
    public Flux<MessageBoundary> getAll(int page, int size);
    public Flux<MessageBoundary> getByRecipient(String recipientEmail, int page, int size);
    public Flux<MessageBoundary> getBySender(String senderEmail, int page, int size);
    public Mono<Void> deleteAllMessages();
}