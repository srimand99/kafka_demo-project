package com.Sri.Kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.Sri.Kafka.payload.Student;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class Consumer {
	
	
	@KafkaListener(topics = "Sri", groupId = "my-group")
	public void consumeMessage(Object message) {
	    if (message instanceof String) {
	        log.info("String message: {}", message);
	    } else if (message instanceof Student) {
	        log.info("Student message: {}", message);
	    } else {
	        log.warn("Unknown type: {}", message);
	    }
	}
	
	//here if i create a 2 groups , if those are subscribed to same topic, both groups will read the message , and if it is student then string object cannot deserialize it.
	
	

}
