package br.senac.am.crudsenac;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CrudsenacApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrudsenacApplication.class, args);
		System.out.println("Teste de uso do Spring"); // Linha foi adicionada para verificar se está ok
	}

}

