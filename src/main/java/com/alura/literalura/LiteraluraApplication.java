package com.alura.literalura;

import com.alura.literalura.principal.Principal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

	public static void main(String[] args) {
		// PASO 1: Inicia todo el framework de Spring Boot
		SpringApplication.run(LiteraluraApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
        /* PASO 2: Creamos el objeto 'Principal' y llamamos al menú.
           Toda la lógica de buscar libros y conectarse a la API
           ahora vive dentro de la clase Principal para mantener el orden.
        */
		Principal principal = new Principal();
		principal.muestraElMenu();
	}
}