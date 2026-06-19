package com.ucs.javaSpring.pdvucs;

import com.ucs.javaSpring.pdvucs.model.entity.CategoryEntity;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.UUID;

@SpringBootApplication

public class PdvucsApplication {
	public static void main(String[] args) {
		SpringApplication.run(PdvucsApplication.class, args);
		CategoryEntity category = new CategoryEntity(UUID.randomUUID(),"Eletronicos");
		System.out.println(category);
	}

}
