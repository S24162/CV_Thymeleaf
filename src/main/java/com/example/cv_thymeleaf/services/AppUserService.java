package com.example.cv_thymeleaf.services;

import com.example.cv_thymeleaf.model.ApplicationUser;
import com.example.cv_thymeleaf.repository.AppUserRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AppUserService implements UserDetailsService {

  private final AppUserRepository appUserRepository;
  private final PasswordEncoder passwordEncoder;
  private static final Logger log = LoggerFactory.getLogger(AppUserService.class);

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//    if (!username.equals("Eugenio")) throw new UsernameNotFoundException("Not a user");
//
//    Set<Role> roles = new HashSet<>();
//    roles.add(new Role(1, "USER"));
//
//    return new ApplicationUser(1L, "Eugenio", passwordEncoder.encode("user"),roles);

    log.info("..in AppUserService(that implements UserDetailsService) 'loadUserByUsername' is invoked");
    return appUserRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("user is not valid"));
  }

  public ApplicationUser getBlankUser(String username, String password) {
    ApplicationUser blankUser = new ApplicationUser();
    blankUser.setUsername(username);
    blankUser.setPassword(passwordEncoder.encode(password));
    return blankUser;
  }

  public ApplicationUser addAppUser(ApplicationUser appUser) {
    log.info("New user with username {} is created by 'addAppUser' method", appUser.getUsername());
    return appUserRepository.save(appUser);
  }

  public void deleteAppUser(Long id) {
    appUserRepository.deleteById(id);
  }

  public ApplicationUser findUserByUsername(String username) {
    return appUserRepository.findByUsername(username).orElse(new ApplicationUser());
  }

}
