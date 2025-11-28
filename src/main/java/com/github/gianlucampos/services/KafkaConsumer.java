package com.github.gianlucampos.services;

import static com.github.gianlucampos.config.KafkaConstants.TEST_GROUP;
import static com.github.gianlucampos.config.KafkaConstants.USERS_TOPIC;

import com.example.avro.UserCreated;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class KafkaConsumer {

    @KafkaListener(topics = USERS_TOPIC, groupId = TEST_GROUP)
    public void consume(UserCreated user) {
        log.info("Recebido: {}, {}", user.getName(), user.getAge());
    }
}
