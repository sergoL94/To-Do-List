package com.example.To_Do_List.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import java.io.Serializable;

@Entity
@Table(name = "tasks")
@Getter
@Setter
public class Task implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Length(min = 5, max = 30)
    private String title;

    @NotBlank
    @Length(min = 1, max = 100)
    private String content;

    @Min(1)
    @Max(10)
    private Integer priority;

    private boolean done = false;

    public Task() {}

    public Task(String title, String content, Integer priority, boolean done) {
        this.title = title;
        this.content = content;
        this.priority = priority;
        this.done = done;
    }
}