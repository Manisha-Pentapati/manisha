package com.manisha.demomanisha.service;


import com.manisha.demomanisha.course.Course;

import java.util.*;

public interface MyService {

    public List<Course> getCourses();
    public  String addCourse(Course course);
    public  Course getCourseByID(long id);
    public  String deleteCourseById(long id);
    public Course updateCourse(Course course);
    public Course updateCourseUsingPut(long id , Course newUser);
    public Course updateCourseUsingPatch(long id,Map<String,String> newInfo);

}
