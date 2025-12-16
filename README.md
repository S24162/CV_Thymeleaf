
This educational app is designed for improving skills in Thymeleaf and Spring Security.
It is an interactive CV with the ability to register new users and modify their data.
Java version 19 (Oracle openjdk 19.0.2).

I use: Bootstrap + Thymeleaf + Spring Boot(v3.1.5) with Spring Security(6.1.5) + H2 database. 
Runnable class: CV_Thymeleaf/src/main/java/com/example/cv_thymeleaf/CvThymeleafApplication.

After the application starts, the page will be available in browser at the address:
http://localhost:8080/

You can view CVs from the index page without logging in.
You can log in with an existing user or admin account.
login/password: user/user; admin/admin; create your own new user.
Logged as a user, you can edit all logged user data.
Logged as an admin, you can delete CVs.
