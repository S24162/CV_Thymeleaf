package com.example.cv_thymeleaf;

import com.example.cv_thymeleaf.model.ApplicationUser;
import com.example.cv_thymeleaf.model.Education;
import com.example.cv_thymeleaf.model.Person;
import com.example.cv_thymeleaf.model.Skill;
import com.example.cv_thymeleaf.repository.RoleRepository;
import com.example.cv_thymeleaf.services.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CvThymeleafApplication {
   public static void main(String[] args) {
      SpringApplication.run(CvThymeleafApplication.class, args);
   }
}
