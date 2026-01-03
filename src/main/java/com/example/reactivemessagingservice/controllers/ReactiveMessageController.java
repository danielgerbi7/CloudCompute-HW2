package com.example.reactivemessagingservice.controllers;


import com.example.reactivemessagingservice.boundaries.MessageBoundary;
import com.example.reactivemessagingservice.services.ReactiveMessageService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/messages")
public class ReactiveMessageController {

    private ReactiveMessageService messages;

    public ReactiveMessageController(ReactiveMessageService messages) {
        this.messages = messages;
    }

    @PostMapping(
            consumes = {MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public Mono<MessageBoundary> createMessage(
            @RequestBody MessageBoundary input) {
        return messages.createMessage(input);
    }


    @GetMapping(
            produces = {MediaType.TEXT_EVENT_STREAM_VALUE})
    public Flux<MessageBoundary> getMessages(
            @RequestParam(name = "search", required = false) String search,
            @RequestParam(name = "value", required = false) String value,
            @RequestParam(name = "size", required = false, defaultValue = "10") int size,
            @RequestParam(name = "page", required = false, defaultValue = "0") int page) {
        if (search == null) {
            return this.messages.getAll(page, size);
        }

        if ("byRecipient".equals(search)) {
            return this.messages.getByRecipient(value, page, size);
        }

        if ("bySender".equals(search)) {
            return this.messages.getBySender(value, page, size);
        }

        return Flux.empty();
    }


    @DeleteMapping()
    public Mono<Void> deleteAllMessages() {
        return this.messages.deleteAllMessages();
    }
}
