package com.example.cv_thymeleaf.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import java.util.Comparator;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfiguration {

   @Value("${h2.path}")
   private String h2Path;

   @Bean
   public PasswordEncoder passwordEncoder() {
      return new BCryptPasswordEncoder();
   }

   @Bean
   public AuthenticationManager authenticationManger(UserDetailsService userDetailsService) {
      System.out.println("In AuthenticationManager (UserDetailsService userDetailsService)");

      DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
      daoAuthenticationProvider.setUserDetailsService(userDetailsService);
      daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
      return new ProviderManager(daoAuthenticationProvider);
   }

   @Bean
   protected SecurityFilterChain filterChain(final HttpSecurity http) throws Exception {

      //- For Lambda example Start
      String str = new String("this is constructor (String str) ");

      Comparator<String> comp1 = new Comparator<String>() {
         @Override
         public int compare(String string, String t1) {
            if (string.length() < t1.length())
               return -1;
            if (string.length() == t1.length())
               return 0;
            else
               return 1;
         }
      };

      Comparator<String> comp2 = (s1, s2) -> {
         return Integer.compare(s1.length(), s2.length());
      };
      //- For Lambda example End

      http.authorizeHttpRequests(authConfig -> {
               // Permit access to static resources (CSS, JS, images)
//         authConfig.requestMatchers("/resources/**", "/static/**", "/css/**", "/js/**", "/images/**").permitAll();

               authConfig.requestMatchers(
                  AntPathRequestMatcher.antMatcher(h2Path + "/**"),
                  AntPathRequestMatcher.antMatcher("/"),
                  AntPathRequestMatcher.antMatcher("/resources/**"),
                  AntPathRequestMatcher.antMatcher("/registration/**"),
                  AntPathRequestMatcher.antMatcher("/unauth/**"),
                  AntPathRequestMatcher.antMatcher("/getSecret"),
                  AntPathRequestMatcher.antMatcher("/postSecret")
               ).permitAll();

               authConfig.requestMatchers(AntPathRequestMatcher.antMatcher("/user/**")).hasAnyAuthority("ADMIN", "USER");
               authConfig.requestMatchers(AntPathRequestMatcher.antMatcher("/admin/**")).hasAnyAuthority("ADMIN");

//         authConfig.requestMatchers(
//            AntPathRequestMatcher.antMatcher("/experience/user/**")).hasAnyRole("ADMIN", "USER");
//         authConfig.requestMatchers(
//            AntPathRequestMatcher.antMatcher("/experience/admin/**")).hasRole("ADMIN");

               // Let all requests that not controlled by AntPathRequestMatcher
//               authConfig.anyRequest().authenticated();
            }
         )
         .csrf(AbstractHttpConfigurer::disable)
         .headers(AbstractHttpConfigurer::disable) // for working of h2-console
//       .formLogin(Customizer.withDefaults()) // Login with browser and form
         .formLogin(formLogin -> formLogin
            .loginPage("/registration/login")
            .loginProcessingUrl("/registration/login")
            .defaultSuccessUrl("/", true)
            .permitAll())
         .logout(logoutConfigurer -> {
               logoutConfigurer.logoutUrl("/registration/logout");
               logoutConfigurer.logoutSuccessUrl("/");
            }
         );
//       .httpBasic(Customizer.withDefaults()); // Login with Insomnia and Basic Auth
      return http.build();
   }


  /*
  @Bean
  UserDetailsService userDetailsService() {
    var admin = User.builder()
       .username("admin")
       .password(passwordEncoder().encode("admin"))
       .roles("USER", "ADMIN")
       .build();
    UserDetails user = User.builder()
       .username("user")
       .password(passwordEncoder().encode("user"))
       .roles("USER")
       .build();
//    return new InMemoryUserDetailsManager(admin, user); - It works the same.
    return new InMemoryUserDetailsManager(Arrays.asList(user, admin));
  }
  */

//  @Bean
//  JdbcUserDetailsManager jdbcUserDetailsManager(DataSource dataSource) {
//    return new JdbcUserDetailsManager(dataSource);
//  }

//  @Bean
//  DataSource dataSource() {
//    return new EmbeddedDatabaseBuilder()
//       .setType(EmbeddedDatabaseType.H2)
//       .addScript(JdbcDaoImpl.DEFAULT_USER_SCHEMA_DDL_LOCATION)
//       .build();
//  }

}
