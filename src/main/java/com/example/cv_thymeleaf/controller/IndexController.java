package com.example.cv_thymeleaf.controller;

import com.example.cv_thymeleaf.model.ApplicationUser;
import com.example.cv_thymeleaf.model.Person;
import com.example.cv_thymeleaf.services.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/")
public class IndexController {

  private final PersonService personService;

  @GetMapping("")
  public String getList(@AuthenticationPrincipal ApplicationUser user,
                        Model model) {
    ApplicationUser sameUser = (ApplicationUser) SecurityContextHolder
       .getContext()
       .getAuthentication()
       .getPrincipal();
    System.out.println("From indexController: example of getting actual authenticated user from context: user name is "
       + sameUser.getUsername() + " with password " + sameUser.getPassword());

    List<Person> personList = personService.getAllPersons();
    System.out.print("using IndexController");

    if (sameUser != null) {
      System.out.println(".. and user is " + (user.getPerson() == null ? "admin isn't a person" : user.getPerson().getName()) );
      model.addAttribute("person", sameUser.getPerson());
    } else System.out.println();
    model.addAttribute("user", sameUser);
    model.addAttribute("personList", personList);

    if (sameUser != null) {
      model.addAttribute("role", sameUser.getAuthorities().stream().findFirst().get().getAuthority());
    }
    return "index";
  }


  @GetMapping("getSecret")
  @CrossOrigin(origins = "http://127.0.0.1:5500")
  @ResponseBody
  public String getSecret() {
    System.out.println("zapytanie getSecret");
    return "[{\"name\": \"Beavis\", \"surname\": \"Butt-head\"}, {\"name\": \"Philip\", \"surname\": \"J.Fry\"}]";
  }

  @PostMapping("postSecret")
  @ResponseBody
  @CrossOrigin(origins = "http://127.0.0.1:5500")
  public String getSecret(@RequestBody String body) {
    System.out.println("zapytanie postSecret: " + body);
      return "OK " + body;
  }

}