package com.github.gianlucampos.controller;

import com.github.gianlucampos.services.KafkaProducer;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/kafka")
public class KafkaController {

    private final KafkaProducer producer;

    @PostMapping("/send")
    public String sendMessage() {
        producer.sendUser();
        return "Mensagem enviada!";
    }
}
