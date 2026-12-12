package cl.gpp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Clase principal del sistema de Gestión de Prácticas Profesionales.
@SpringBootApplication(scanBasePackages = {
    "cl.gpp",
    "com.saborgourmet.practicas"
})
public class GestionPracticasApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionPracticasApplication.class, args);
    }

}