package com.Sri.Kafka.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Sri.Kafka.payload.Student;
import com.Sri.Kafka.producer.KafkaProducer;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/message/api/v1")
@RequiredArgsConstructor

public class Messagecontroller {
	
	public final KafkaProducer kafkaproducer;
	
	@PostMapping
	public ResponseEntity<String> sendmessage(@RequestBody String message){
		
		kafkaproducer.sendmessage(message);
		return ResponseEntity.ok("message queued succesfully");
		
	}
	
	@PostMapping("/json")
	public ResponseEntity<String> sendjsonmessage(@RequestBody Student student){
		
		kafkaproducer.sendjsonmessage(student);
		
		return ResponseEntity.ok("message json queued succesfully");
		
	}
	
	
	

}
