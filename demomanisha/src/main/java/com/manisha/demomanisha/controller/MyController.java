package com.manisha.demomanisha.controller;
import com.manisha.demomanisha.course.Course;
import com.manisha.demomanisha.service.MyService;
import com.manisha.demomanisha.service.MyServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class MyController{

    @Autowired
    public MyService myService;

    @GetMapping("/courses")
    public List<Course> getCourses(){
        System.out.println("Welocme in getcourses");
        return myService.getCourses();
    }

    @PostMapping("/courses/addcourse")
    public Course addCourses(@RequestBody Course course){
        System.out.println("Welcome in addCourses "+course);
        myService.addCourse(course);
        return course;
    }


    @DeleteMapping("/courses/{id}")
    public void deleteCourseById(@PathVariable long id){
        System.out.println("Welcome in deleteCourseById");
        myService.deleteCourseById(id);
    }

    @PatchMapping("/courses/{id}")
    public Course
    changeCourseByUsingPatch(@PathVariable long id,@RequestBody Map<String,String> newInfo){
        System.out.println("Welcome in Patch");
        return myService.updateCourseUsingPatch(id,newInfo);
    }

    @GetMapping("courses/header")
    public String
    UsingHeader(@RequestHeader("name") String name){
        System.out.println(name);
        return "Successfully Done";
    }


}