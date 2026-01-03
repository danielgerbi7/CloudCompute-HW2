package com.example.reactivemessagingservice.services;

import com.example.reactivemessagingservice.boundaries.MessageBoundary;
import com.example.reactivemessagingservice.repositories.ReactiveMessageCrud;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.HashMap;
import java.util.regex.Pattern;

@Service
public class ReactiveMessageServiceImpl implements ReactiveMessageService {

    private final ReactiveMessageCrud messageCrud;

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");

    public ReactiveMessageServiceImpl(ReactiveMessageCrud messageCrud) {
        this.messageCrud = messageCrud;
    }

    @Override
    public Mono<MessageBoundary> createMessage(MessageBoundary input) {
        return Mono.just(input)
                .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing body")))
                .flatMap(this::validateForCreate)
                .map(this::prepareForCreate)
                .map(MessageBoundary::toEntity)
                .flatMap(this.messageCrud::save)
                .map(MessageBoundary::new);
    }

    @Override
    public Flux<MessageBoundary> getAll(int page, int size) {
        Pageable pageable = createPageable(page, size);
        return this.messageCrud
                .findAllByIdNotNull(pageable)
                .map(MessageBoundary::new);
    }

    @Override
    public Flux<MessageBoundary> getByRecipient(String recipientEmail, int page, int size) {
        if (isValidEmail(recipientEmail)) {
            return Flux.error(new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid recipient email"));
        }

        PageRequest pageable = createPageable(page, size);
        return this.messageCrud
                .findByTarget(recipientEmail, pageable)
                .map(MessageBoundary::new);
    }

    @Override
    public Flux<MessageBoundary> getBySender(String senderEmail, int page, int size) {
        if (isValidEmail(senderEmail)) {
            return Flux.error(new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid sender email"));
        }

        PageRequest pageable = createPageable(page, size);
        return this.messageCrud
                .findBySender(senderEmail, pageable)
                .map(MessageBoundary::new);
    }

    @Override
    public Mono<Void> deleteAllMessages() {
        return this.messageCrud.deleteAll();
    }

    private Mono<MessageBoundary> validateForCreate(MessageBoundary input) {
        if (input == null) {
            return Mono.error(new ResponseStatusException(HttpStatus.BAD_REQUEST, "Message is null"));
        }

        if (isValidEmail(input.getTarget())) {
            return Mono.error(new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid target email"));
        }

        if (isValidEmail(input.getSender())) {
            return Mono.error(new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid sender email"));
        }

        if (input.getTitle() == null || input.getTitle().trim().isEmpty()) {
            return Mono.error(new ResponseStatusException(HttpStatus.BAD_REQUEST, "Title must not be empty"));
        }

        return Mono.just(input);
    }

    private MessageBoundary prepareForCreate(MessageBoundary input) {
        input.setId(null);

        OffsetDateTime now = OffsetDateTime.now(ZoneOffset.UTC);
        input.setPublicationTimestamp(now);


        if (input.getUrgent() == null) {
            input.setUrgent(false);
        }

        if (input.getMoreDetails() == null) {
            input.setMoreDetails(new HashMap<>());
        }

        return input;
    }

    private PageRequest createPageable(int page, int size) {
        if (page < 0 || size <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid pagination params");
        }

        return PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "publicationTimestamp"));
    }

    private boolean isValidEmail(String email) {
        return email == null || !EMAIL_PATTERN.matcher(email).matches();
    }
}
