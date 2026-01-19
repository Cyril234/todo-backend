package com.cyril.tasks.controler;

import com.cyril.tasks.dto.CreateUserRequest;
import com.cyril.tasks.dto.DtoMapper;
import com.cyril.tasks.dto.UserDto;
import com.cyril.tasks.repository.User;
import com.cyril.tasks.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "https://todo-list-frontend-webapp.azurewebsites.net/")
@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // POST /users
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserDto createUser(@RequestBody CreateUserRequest request) {
        User user = userService.addUser(request.password());
        return DtoMapper.toUserDto(user);
    }
}
