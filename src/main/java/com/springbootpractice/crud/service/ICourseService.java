package com.springbootpractice.crud.service;

import com.springbootpractice.crud.dto.CourseDto;
import java.util.List;

public interface  ICourseService {

    CourseDto createCourse(CourseDto courseDto);
    CourseDto getCourseById(Long id);
    List<CourseDto> getAllCourses();
    CourseDto updateCourse(Long id, CourseDto courseDto);
    void deleteCourse(Long id);
}

