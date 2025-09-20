package com.app;

import com.app.entity.User;
import com.app.repository.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@SpringBootApplication
public class SpringFlywayApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringFlywayApplication.class, args);
	}

    @Autowired
    private IUserRepository iUserRepository;
    @GetMapping
    public ResponseEntity<List<User>> findAllUsers() {
        return ResponseEntity.ok( this.iUserRepository.findAll());
    }
}
