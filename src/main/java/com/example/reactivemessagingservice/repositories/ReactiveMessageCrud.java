package com.example.reactivemessagingservice.repositories;

import com.example.reactivemessagingservice.entities.MessageEntity;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;

import org.springframework.data.domain.Pageable;

public interface ReactiveMessageCrud extends ReactiveMongoRepository<MessageEntity, String> {

    Flux<MessageEntity> findAllByIdNotNull(Pageable pageable);

    Flux<MessageEntity> findByTarget(String target, Pageable pageable);

    Flux<MessageEntity> findBySender(String sender, Pageable pageable);
}
