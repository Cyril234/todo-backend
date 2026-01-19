package com.cyril.tasks.dto;

public record ToDoDto(
        Integer id,
        String text,
        boolean tickedOff
) {}