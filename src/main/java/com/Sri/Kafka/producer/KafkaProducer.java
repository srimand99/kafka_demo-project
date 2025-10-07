package com.Sri.Kafka.producer;

import org.springframework.messaging.Message;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

import com.Sri.Kafka.payload.Student;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@Getter
public class KafkaProducer {
	
	private final KafkaTemplate<String, String> kafkatemplate;
	private final KafkaTemplate<String, Student> kafkatemplate1; 
	
	
	public void sendmessage(String message) {
		
		log.info(String.format("sending message to topic sri  %s", message));
		kafkatemplate.send("Sri", message);
		
	}
	
	public void sendjsonmessage(Student student) {
	    log.info(String.format("sending message to topic sri  %s", student));

	    // Create Kafka message
	    Message<Student> message = MessageBuilder.withPayload(student)
                .setHeader(KafkaHeaders.TOPIC, "Sri")
                .build();
	    kafkatemplate1.send(message);
	}
		
}

