package com.example.cv_thymeleaf.controller;

import com.example.cv_thymeleaf.services.AppUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.view.RedirectView;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {

   private final AppUserService appUserService;

   @PreAuthorize("#id != 2L and (hasAuthority('ADMIN') or hasAuthority('USER'))")
   @PostMapping("/delete/{id}")
   @PostAuthorize("#id != 3L")
   public RedirectView postDeleteUser(@PathVariable Long id) {
      if (id == 3)
         System.out.println("      @@@ Usunęło, ale @PostAuthorize z class.AdminController przeszkadża zwrotu RedirectView");
      appUserService.deleteAppUser(id);
      return new RedirectView("/");
   }
}
