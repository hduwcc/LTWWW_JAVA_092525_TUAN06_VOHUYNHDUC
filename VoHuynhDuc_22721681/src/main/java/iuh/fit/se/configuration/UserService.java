package iuh.fit.se.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserService {

    @Bean
    public Group groupService(){
        return new Group("Admin Group");
    }
    @Bean
    public User userService(){
        return new User("123456", "User 01", groupService());
    }
}
