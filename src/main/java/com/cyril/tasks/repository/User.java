package com.cyril.tasks.repository;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users") // "user" ist oft reserviert -> sicherer so
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String password;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private Set<ToDo> toDoSet = new HashSet<>();

    public User() {
    }

    public User(String password) {
        this.password = password;
    }

    public Integer getId() {
        return id;
    }

    // id-setter kann man weglassen, aber ich lasse ihn drin fürs Schulprojekt
    public void setId(Integer id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Set<ToDo> getToDoSet() {
        return toDoSet;
    }

    public void setToDoSet(Set<ToDo> toDoSet) {
        this.toDoSet = toDoSet;
    }
}
