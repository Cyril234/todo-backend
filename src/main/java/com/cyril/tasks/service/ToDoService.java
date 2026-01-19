package com.cyril.tasks.service;

import com.cyril.tasks.repository.ToDo;
import com.cyril.tasks.repository.ToDoRepository;
import com.cyril.tasks.repository.User;
import com.cyril.tasks.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ToDoService {

    private final ToDoRepository toDoRepository;
    private final UserRepository userRepository;

    public ToDoService(ToDoRepository toDoRepository, UserRepository userRepository) {
        this.toDoRepository = toDoRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public ToDo addToDo(Integer userId, String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Todo-Text darf nicht leer sein");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User nicht gefunden: " + userId));

        ToDo todo = new ToDo(text, false, user);
        return toDoRepository.save(todo);
    }

    @Transactional(readOnly = true)
    public List<ToDo> getAllToDosByUser(Integer userId) {
        // optional: sicherstellen, dass User existiert
        if (!userRepository.existsById(userId)) {
            throw new RuntimeException("User nicht gefunden: " + userId);
        }
        return toDoRepository.findByUserId(userId);
    }

    @Transactional
    public void deleteToDo(Integer todoId) {
        if (!toDoRepository.existsById(todoId)) {
            throw new RuntimeException("Todo nicht gefunden: " + todoId);
        }
        toDoRepository.deleteById(todoId);
    }

    //@Transactional
    //public ToDo tickOffToDo(Integer todoId) {
    //    ToDo todo = toDoRepository.findById(todoId)
    //            .orElseThrow(() -> new RuntimeException("Todo nicht gefunden: " + todoId));
    //
    //    todo.setTickedOff(true);
    //    return toDoRepository.save(todo);
    //}

    // falls du lieber "toggle" willst:
    @Transactional
    public ToDo setTickedOff(Integer todoId, boolean tickedOff) {
        ToDo todo = toDoRepository.findById(todoId)
                .orElseThrow(() -> new RuntimeException("Todo nicht gefunden: " + todoId));

        todo.setTickedOff(tickedOff);
        return toDoRepository.save(todo);
    }
}
