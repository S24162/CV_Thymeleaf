package com.example.cv_thymeleaf.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class RegisterDto {
   @NotBlank(message = "it shouldn't be blank")
   private String username;

   @Size(min = 6, message = "min length is 6")
   private String password;

   @Override
   public String toString() {
      return "RegisterDto{" +
         "username='" + username + '\'' +
         ", password='" + password + '\'' +
         '}';
   }
}
