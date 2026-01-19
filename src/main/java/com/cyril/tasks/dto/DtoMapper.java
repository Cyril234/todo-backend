package com.cyril.tasks.dto;

import com.cyril.tasks.repository.ToDo;
import com.cyril.tasks.repository.User;

public class DtoMapper {

    public static UserDto toUserDto(User user) {
        return new UserDto(user.getId());
    }

    public static ToDoDto toToDoDto(ToDo todo) {
        return new ToDoDto(
                todo.getId(),
                todo.getText(),
                todo.isTickedOff()
        );
    }
}