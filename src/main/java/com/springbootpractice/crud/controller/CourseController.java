package com.springbootpractice.crud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.springbootpractice.crud.service.ICourseService;
import com.springbootpractice.crud.dto.CourseDto;
import com.springbootpractice.crud.entity.Course; // not needed as DTO will take care
import lombok.RequiredArgsConstructor;
import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {

    @Autowired
    private final ICourseService courseService;

    @GetMapping("/home")
    public ResponseEntity<String> home() {
        return ResponseEntity.ok("Hi!!! There from Home");
    }

    @PostMapping("/add")
    public ResponseEntity<CourseDto> createCourse(@RequestBody CourseDto courseDto) {
        CourseDto saved = courseService.createCourse(courseDto);
        return ResponseEntity.created(URI.create("/api/v1/courses/" + saved.getId())).body(saved);
    }

//    @PostMapping("/add")
//    public ResponseEntity<Course> addCourse(@RequestBody Course course) {
//        Course newCourse = courseService.addCourse(course);
//        return new ResponseEntity<>(newCourse, HttpStatus.OK);
//    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseDto> getCourseById(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getCourseById(id));
    }

    @GetMapping("all")
    public ResponseEntity<List<CourseDto>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseDto> updateCourse(
            @PathVariable Long id,
            @RequestBody CourseDto courseDto) {
        return ResponseEntity.ok(courseService.updateCourse(id, courseDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }
}
