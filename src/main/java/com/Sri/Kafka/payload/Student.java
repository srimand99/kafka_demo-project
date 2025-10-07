package com.Sri.Kafka.payload;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@RequiredArgsConstructor
@ToString
public class Student {
	
	private String name;
	private int age ;
	private String course;

}

