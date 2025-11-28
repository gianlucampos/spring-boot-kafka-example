package com.github.gianlucampos.services;

import static com.github.gianlucampos.config.KafkaConstants.USERS_TOPIC;

import com.example.avro.UserCreated;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@AllArgsConstructor
@Service
public class KafkaProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendUser() {
        UserCreated user = UserCreated.newBuilder()
            .setId("u1")
            .setName("Manuela")
            .setAge(22)
            .build();

        kafkaTemplate.send(USERS_TOPIC, user);
    }
}
