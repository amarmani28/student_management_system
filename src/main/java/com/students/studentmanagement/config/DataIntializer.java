//package com.students.studentmanagement.config;
//import com.students.studentmanagement.model.Users;
//import com.students.studentmanagement.repository.UsersRepository;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.crypto.password.PasswordEncoder;
//@Configuration
//public class DataIntializer {
//    @Bean
//    CommandLineRunner loadSampleData(UsersRepository usersRepository, PasswordEncoder passwordEncoder){
//
//       return args->{
//           String adminUsername = System.getenv("ADMIN_USERNAME");
//           String adminPassword = System.getenv("ADMIN_PASSWORD");
//           if(!usersRepository.existsByUsername("Admin")) {
//               Users users = new Users();
//               users.setUsername("Admin");
//               users.setPassword(passwordEncoder.encode("admin@123"));
//               users.setActive(true);
//               usersRepository.save(users);
//           }
//       };
//    }
//}
package com.students.studentmanagement.config;

import com.students.studentmanagement.model.Users;
import com.students.studentmanagement.repository.UsersRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataIntializer {

    @Bean
    CommandLineRunner loadSampleData(
            UsersRepository usersRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            String adminUsername = System.getenv("ADMIN_USERNAME");
            String adminPassword = System.getenv("ADMIN_PASSWORD");

            if (!usersRepository.existsByUsername(adminUsername)) {

                Users users = new Users();

                users.setUsername(adminUsername);
                users.setPassword(passwordEncoder.encode(adminPassword));
                users.setActive(true);

                usersRepository.save(users);
            }
        };
    }
}