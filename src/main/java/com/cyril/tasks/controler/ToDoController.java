package com.cyril.tasks.controler;

import com.cyril.tasks.dto.*;
import com.cyril.tasks.repository.ToDo;
import com.cyril.tasks.service.ToDoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "https://todo-list-frontend-webapp.azurewebsites.net/")
@RestController
public class ToDoController {

    private final ToDoService toDoService;

    public ToDoController(ToDoService toDoService) {
        this.toDoService = toDoService;
    }

    // POST /users/{userId}/todos
    @PostMapping("/users/{userId}/todos")
    @ResponseStatus(HttpStatus.CREATED)
    public ToDoDto addToDo(
            @PathVariable Integer userId,
            @RequestBody CreateToDoRequest request
    ) {
        ToDo todo = toDoService.addToDo(userId, request.text());
        return DtoMapper.toToDoDto(todo);
    }

    // GET /users/{userId}/todos
    @GetMapping("/users/{userId}/todos")
    public List<ToDoDto> getUserToDos(@PathVariable Integer userId) {
        return toDoService.getAllToDosByUser(userId)
                .stream()
                .map(DtoMapper::toToDoDto)
                .toList();
    }

    // DELETE /todos/{todoId}
    @DeleteMapping("/todos/{todoId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteToDo(@PathVariable Integer todoId) {
        toDoService.deleteToDo(todoId);
    }

    // PUT /todos/{todoId}/tick
    //@PutMapping("/todos/{todoId}/tick")
    //public ToDoDto tickOff(@PathVariable Integer todoId) {
    //    ToDo todo = toDoService.tickOffToDo(todoId);
    //    return DtoMapper.toToDoDto(todo);
    //}

    // PUT /todos/{todoId}
    @PutMapping("/todos/{todoId}")
    public ToDoDto setTickedOff(
            @PathVariable Integer todoId,
            @RequestBody UpdateTickRequest request
    ) {
        ToDo todo = toDoService.setTickedOff(todoId, request.tickedOff());
        return DtoMapper.toToDoDto(todo);
    }
}
