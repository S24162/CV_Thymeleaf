
This educational app is designed for improving skills in Thymeleaf and Spring Security.  
It is an interactive CV with the ability to register new users and modify their data.  
Java version 19.  

I used: Bootstrap + Thymeleaf + Spring Boot(v3.1.5) with Spring Security(6.1.5) + H2 database.   
Runnable class: CV_Thymeleaf/src/main/java/com/example/cv_thymeleaf/CvThymeleafApplication.   

After the application starts, the page will be available in the browser at:  
http://localhost:8080/

You can view CVs from the index page without logging in.  
When logged in as a user, you can view different CVs and also edit your own.  
When logged in as an admin, you can delete CVs.  
login/password: user/user; admin/admin; create your own new user.  
