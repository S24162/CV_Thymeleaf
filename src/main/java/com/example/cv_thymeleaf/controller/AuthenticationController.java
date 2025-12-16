package com.example.cv_thymeleaf.controller;

import com.example.cv_thymeleaf.dto.RegisterDto;
import com.example.cv_thymeleaf.model.ApplicationUser;
import com.example.cv_thymeleaf.services.AuthenticationService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

@Controller
@AllArgsConstructor
@CrossOrigin("*")
@RequestMapping("/registration")
public class AuthenticationController {

   private AuthenticationService authenticationService;

   @GetMapping("/login")
   public String getLogin(@NotNull Model model) {
      model.addAttribute("condition", false);
      return "/auth/login";
   }

//   @PostMapping("/login")
//   public RedirectView postLogin(@RequestParam String username, @RequestParam String password) {
////    authenticationService.loginUser(username, password);
//      System.out.println("!!!!");
//      return new RedirectView("/");
//   }

   @GetMapping("/register")
   public String getRegisterUser(final Model model) {
      model.addAttribute("registerDto", new RegisterDto());
      return "/auth/register";
   }

   @PostMapping("/register")
   public String postRegisterUser(@Valid @ModelAttribute RegisterDto registerDto,
                                        final BindingResult errors,
                                        @NotNull Model model) {
      System.out.println(registerDto.toString());

      if (errors.hasErrors()) {
         System.out.println("error is here");
         return "auth/register";
      }

      ApplicationUser newUser = authenticationService.registerUser(registerDto.getUsername(), registerDto.getPassword());
      model.addAttribute("newUser", newUser);
      model.addAttribute("condition", true);
      return "/auth/login";
   }

}
