package com.fsad.product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * SpringJpqlApplication – Main Entry Point
 *
 * @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan
 *
 * On startup:
 *  1. H2 in-memory database is created
 *  2. Hibernate auto-creates the PRODUCT table from the @Entity class
 *  3. data.sql inserts 15 sample product records
 *  4. REST endpoints are available at http://localhost:8080/products
 *  5. H2 console available at http://localhost:8080/h2-console
 */
@SpringBootApplication
public class SpringJpqlApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringJpqlApplication.class, args);
        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println(  "║   FSAD Skill-8 | Spring Boot JPQL & Query Methods    ║");
        System.out.println(  "╠══════════════════════════════════════════════════════╣");
        System.out.println(  "║  App     : http://localhost:8080/products             ║");
        System.out.println(  "║  H2 DB   : http://localhost:8080/h2-console           ║");
        System.out.println(  "║  JDBC URL: jdbc:h2:mem:productdb                      ║");
        System.out.println(  "╚══════════════════════════════════════════════════════╝\n");
    }
}
