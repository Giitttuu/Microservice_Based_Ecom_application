package com.app.ecom;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//  @Controller : Returns HTML views , looks for HTML pages
/*  @RestController is an annotation that tells Spring:
    This class handles HTTP requests,
    and the methods should return data directly as the response body.
*/


@RestController  // marks a class as a REST API controller
@RequiredArgsConstructor
public class UserController {

//    @Autowired
//    generate constructor
//    @RequiredArgsConstructor

    private final UserService userService;

    @GetMapping("/api/users")
    public List<User> getAllUsers(){
        return userService.fetchAllUsers();
    }

    @PostMapping("/api/users")
    public String createUser(@RequestBody User user){
        userService.addUser(user);
        return "User added successfully";
    }
}
