package com.springbootpractice.crud.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString

// @Table(name = "course") // Ensure this matches your intended table name - Not Needed
// It is not needed because it is needed when Class name and the table name you want to have is different,
// otherwise JPA/Hibernate uses the same name for the DB Table name creation as the class name.
public class Course {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    // @NonNull(message="Name, Description, Price can't be empty") - @NotNull (or @NotBlank for strings) → validation at API/Java level.
    // OR @Column(nullable = false) - enforcement at DB level.
    private String name;
    private String description;
    private Double price;
}

