package com.Sri.Kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
//proxyBeanMethods = false No CGLIB subclass needs to be created and Encourages constructor injection instead of calling bean methods manually.
public class KafkaTopicConfig {

	
	//For external libraries/classes where you cannot put @Component (e.g., Kafka NewTopic, DataSource beans).
	
	@Bean
	//SriTopic bean is managed by Spring. Anywhere you @Autowired NewTopic SriTopic, Spring injects the same singleton instance.
	//predifined Kafka class representing a topic.(new topic)
	public NewTopic SriTopic() {
		
		
		  //Provides a fluent API to create NewTopic instances more readably.You don’t have to deal with short casting for replication factor or manually instantiate NewTopic.
		return TopicBuilder.
				name("Sri").
				partitions(1).
				replicas(1).
				build();  // returns NewTopic instance( builder pattern)
		
	}
}
