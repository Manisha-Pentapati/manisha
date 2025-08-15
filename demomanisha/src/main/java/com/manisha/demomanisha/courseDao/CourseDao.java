package com.manisha.demomanisha.courseDao;

import com.manisha.demomanisha.course.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseDao extends JpaRepository<Course,long> {
}
