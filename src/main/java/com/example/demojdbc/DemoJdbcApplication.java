package com.example.demojdbc;

import com.example.demojdbc.model.Alien;
import com.example.demojdbc.repository.repo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoJdbcApplication {

    public static void main(String[] args) {
        ApplicationContext context=SpringApplication.run(DemoJdbcApplication.class, args);

        Alien alien=context.getBean(Alien.class);
        alien.setId(111);
        alien.setName("kavya");
        alien.setTech("soft");

        repo repository=context.getBean(repo.class);
        repository.save(alien);

        System.out.println(repository.findAll());
    }

}
