package com.springbootpractice.crud.mapper;


import com.springbootpractice.crud.dto.CourseDto;
import com.springbootpractice.crud.entity.Course;

// In industry, MapStruct is preferred over manual mapping.

public class CourseMapper {

    // Convert Course Entity to Course DTO
    public static CourseDto toDto(Course course) {
        return CourseDto.builder()
                .id(course.getId())
                .name(course.getName())
                .description(course.getDescription())
                .price(course.getPrice())
                .build();
    }

    // Convert CourseDto to Course Entity
    public static Course toEntity(CourseDto dto) {
        return Course.builder()
                .id(dto.getId())
                .name(dto.getName())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .build();
    }
}
