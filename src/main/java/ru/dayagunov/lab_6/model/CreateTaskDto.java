package ru.dayagunov.lab_6.model;

import lombok.*;


@Getter
@Setter
public class CreateTaskDto {
    private String description;
    private Boolean completed;
    private Integer amount;
}
