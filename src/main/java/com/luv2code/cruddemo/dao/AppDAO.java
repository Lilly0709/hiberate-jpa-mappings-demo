package com.luv2code.cruddemo.dao;

import com.luv2code.cruddemo.entity.Course;
import com.luv2code.cruddemo.entity.Instructor;
import com.luv2code.cruddemo.entity.InstructorDetail;
import com.luv2code.cruddemo.entity.Student;

import java.util.List;

public interface AppDAO
{
     void save(Instructor theInstructor);
     Instructor findInstructorById(int id);
     void delete(int id);
     InstructorDetail findInstructorDetailById(int id);
     void deleteInstructorDetail(int id);
     List<Course> findCoursesForInstructor(int id);
     Instructor findInstructoryIdJoinFetch(int id);
     void updateInstructor(Instructor instructor);
     void updateCourse(Course course);
     Course findCourseById(int id);
     void deleteCourseById(int id);
     void saveCourse(Course course);
     Course findCourseAndReviewByCourseId(int id);
     Course findCourseAndStudentByCourseId(int id);
     Student findStudentAndCourseByStudentId(int id);
     void updateStudent(Student stu);
     void deleteStudent(int id);

}
