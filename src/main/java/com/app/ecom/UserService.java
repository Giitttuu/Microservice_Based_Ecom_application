package com.app.ecom;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

// @Service is a Spring annotation used to mark a class as a service layer component.
/* When Spring starts, it scans your project for classes annotated with @Service and:
        Creates an object (a bean) of that class.
        Stores it in the Spring container.
        Makes it available for dependency injection. */

/* What happens if you don't use @Service?
    Spring will not create a bean for this class.
    your application will fail to start
 */

@Service
public class UserService {

    private List<User> userList = new ArrayList<>();

    public List<User> fetchAllUsers(){
        return userList;
    }

    public List<User> addUser(User user){
        userList.add(user);
        return userList;
    }
}
