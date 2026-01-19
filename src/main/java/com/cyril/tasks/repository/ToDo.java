package com.cyril.tasks.repository;

import jakarta.persistence.*;

@Entity
@Table(name = "todo")
public class ToDo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String text;

    @Column(nullable = false)
    private boolean tickedOff = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public ToDo() {
        // default constructor for JPA
    }

    public ToDo(String text, boolean tickedOff, User user) {
        this.text = text;
        this.tickedOff = tickedOff;
        this.user = user;
    }

    public Integer getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public boolean isTickedOff() {
        return tickedOff;
    }

    public void setTickedOff(boolean tickedOff) {
        this.tickedOff = tickedOff;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}