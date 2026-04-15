package com.empresa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.client.RestTemplate;

import com.empresa.entity.DataPais;
import com.empresa.entity.Pais;
import com.empresa.repository.PaisRepository;

import lombok.extern.apachecommons.CommonsLog;

@CommonsLog
@SpringBootApplication
public class Semana06ConsumoServicioRestApplication implements CommandLineRunner {

	@Autowired
	private PaisRepository paisRepository;
	
	public static void main(String[] args) {
		SpringApplication.run(Semana06ConsumoServicioRestApplication.class, args);
		
		log.info("Iniciando la aplicación...");
		
//		String url = "https://jsonplaceholder.typicode.com/users";
//		RestTemplate restTemplate = new RestTemplate();
//		User[] users = restTemplate.getForObject(url, User[].class);
//		for (User user : users) {
//			log.info("Usuario: " + user.getName() + ", Email: " + user.getEmail());
//		}


		
	}

	@Override
	public void run(String... args) throws Exception {
		String url = "https://restcountries.com/v3.1/all?fields=name";
		RestTemplate restTemplate = new RestTemplate();
		DataPais[] paises = restTemplate.getForObject(url, DataPais[].class);
		for (DataPais objPais : paises) {
			log.info("pais: " + objPais.getName().getCommon());
			
			Pais pais = new Pais();
			pais.setNombre(objPais.getName().getCommon());
			paisRepository.save(pais);
		}	
	}
	
}
