package com.example.reactivemessagingservice.init;

import com.example.reactivemessagingservice.entities.MessageEntity;
import com.example.reactivemessagingservice.repositories.ReactiveMessageCrud;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.Map;

@Profile("dev")
@Component
public class DataInitializer implements CommandLineRunner {

    private final ReactiveMessageCrud messageCrud;

    public DataInitializer(ReactiveMessageCrud messageCrud) {
        this.messageCrud = messageCrud;
    }

    @Override
    public void run(String... args) {
        messageCrud.count()
                .filter(count -> count == 0)
                .flatMapMany(ignored -> messageCrud.saveAll(
                        Flux.just(
                                build("yarden@gmail.com", "daniel@gmail.com", "Hello Reactive World!", false,
                                        Map.of("firstAttribute", "detailed text", "anotherAttribute", 42)),
                                build("ben@s.afeka.ac.il", "yarden@afeka.ac.il", "Welcome!", true,
                                        Map.of("course", "cloud", "hw", 2)),
                                build("gal@afeka.ac.il", "ben@afeka.ac.il", "Reminder", false,
                                        Map.of("course", "android", "hw", "1"))
                        )
                ))
                .subscribe();
    }

    private MessageEntity build(String target, String sender, String title, boolean urgent, Map<String, Object> moreDetails) {
        MessageEntity e = new MessageEntity();
        e.setTarget(target);
        e.setSender(sender);
        e.setTitle(title);
        e.setUrgent(urgent);
        e.setMoreDetails(moreDetails);
        e.setPublicationTimestamp(new Date());
        return e;
    }
}
