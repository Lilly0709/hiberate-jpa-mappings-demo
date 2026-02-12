package com.luv2code.cruddemo;

import com.luv2code.cruddemo.dao.AppDAO;
import com.luv2code.cruddemo.entity.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(AppDAO appDAO)
	{
		return runner-> {
			//createInstructor(appDAO);
			//findInstructorById(appDAO);
			//deleteInstructor(appDAO);
			//deleteCourseById(appDAO);
			deleteStudentById(appDAO);
			//findInstructorDetailById(appDAO);
			//deleteInstructorDetail(appDAO);
			//createInstructorWithCourses(appDAO);
			//findInstructorWithCourses(appDAO);
			//findInstructorByIdJoinFetch(appDAO);
			//updateInstructor(appDAO);
			//updateCourse(appDAO);
			//createCourseAndReviews(appDAO);
			//findCourseAndReviewsById(appDAO);
			//deleteCourseAndReviews(appDAO);
			//createStudentAndCourse(appDAO);
			//findCourseAndStudentByCourseId(appDAO);
			//findStudentAndCourseByStudentId(appDAO);
//addMoreCoursesForStudent(appDAO);
		};
	}

	private void deleteStudentById(AppDAO appDAO)
	{
		int id= 1;
		appDAO.deleteStudent(id);
		System.out.println("Deleted!!!");
	}

	private void addMoreCoursesForStudent(AppDAO appDAO)
	{
		int theId = 2;
		Student student = appDAO.findStudentAndCourseByStudentId(theId);
		student.addCourse(new Course("Core Java"));
		student.addCourse(new Course("Python"));
		System.out.println("Updated Student !!!"+ student);
		System.out.println("Updated Courses!!!"+student.getCourseList());
		appDAO.updateStudent(student);
		System.out.println("Updated !!!");
	}

	private void findStudentAndCourseByStudentId(AppDAO appDAO)
	{
		int theId = 1;
		Student tempStudent = appDAO.findStudentAndCourseByStudentId(theId);
		System.out.println("Student:"+tempStudent);
		System.out.println("Course:"+tempStudent.getCourseList());

	}

	private void findCourseAndStudentByCourseId(AppDAO appDAO)
	{
		int theId = 10;
		Course tempCourse = appDAO.findCourseAndStudentByCourseId(theId);
		System.out.println("Course:"+tempCourse);
		System.out.println("Students:"+tempCourse.getStudents());

	}

	private void createStudentAndCourse(AppDAO appDAO)
	{
		Course tempCourse = new Course("Salesforce Admin");
		Student student1 = new Student("Sasikala","Natesan","sasi@gmail.com");
		Student student2 = new Student("Gomathy","Natesan","gomathy@gmail.com");
		tempCourse.addStudent(student1);
		tempCourse.addStudent(student2);
		appDAO.saveCourse(tempCourse);
		System.out.println("Course:"+tempCourse);
		System.out.println("Students:"+tempCourse.getStudents());
		System.out.println("Saved!!!!!!!!");
	}

	private void deleteCourseAndReviews(AppDAO appDAO)
	{
		int id=10;
		appDAO.deleteCourseById(id);
		System.out.println("Deleted!!!!!!!!");
	}

	private void findCourseAndReviewsById(AppDAO appDAO)
	{
		int id = 10;
		Course tempCourse = appDAO.findCourseAndReviewByCourseId(id);
		System.out.println("Course : " + tempCourse);
		System.out.println("Reviews : " + tempCourse.getReviewsList());
	}

	private void createCourseAndReviews(AppDAO appDAO)
	{
		Course tempCourse = new Course();
		tempCourse.setTitle("Salesforce Developer");
		tempCourse.add(new Review("Great Course"));
		tempCourse.add(new Review("Worst Instructor"));
		tempCourse.add(new Review("I highly recommend this Course"));
		appDAO.saveCourse(tempCourse);
		System.out.println("Saved successfully!!!");
		System.out.println("Saved Course : " + tempCourse);
		System.out.println("Saved Reviews : "+tempCourse.getReviewsList());
	}

	private void deleteCourseById(AppDAO appDAO)
	{
		int id=10;
		appDAO.deleteCourseById(id);
		System.out.println("Deleted!!!");
	}

	private void updateCourse(AppDAO appDAO)
	{
		int id = 12;
		Course tempCourse = appDAO.findCourseById(id);
		System.out.println("Before update:" + tempCourse);
		tempCourse.setTitle("Core Java");
		appDAO.updateCourse(tempCourse);
		System.out.println("After update:" + tempCourse);
	}

	private void updateInstructor(AppDAO appDAO)
	{
		int theId = 2;
		Instructor updateInstructor = appDAO.findInstructorById(theId);
		System.out.println("Before update:" + updateInstructor);
		updateInstructor.setLastName("VK");
		appDAO.updateInstructor(updateInstructor);
		System.out.println("After update:" + updateInstructor);
	}

	private void findInstructorByIdJoinFetch(AppDAO appDAO)
	{
		int theId = 2;
		Instructor tempInstructor = appDAO.findInstructoryIdJoinFetch(theId);
		System.out.println("Instructor:" + tempInstructor);
		System.out.println("Courses:" + tempInstructor.getCourses());
	}

	private void findInstructorWithCourses(AppDAO appDAO)
	{
		int theId = 2;
		Instructor instructor = appDAO.findInstructorById(theId);
		System.out.println("Instructor:" + instructor);
		List<Course> courses = appDAO.findCoursesForInstructor(theId);
		instructor.setCourses(courses);
		System.out.println("Courses for the Instructor:" + instructor.getCourses());
	}

	private void createInstructorWithCourses(AppDAO appDAO)
	{
		Instructor aInstructor = new Instructor();
		InstructorDetail aInstructorDetail =  new InstructorDetail();
		aInstructorDetail.setYoutubeChannel("http://shayann.com/youtube");
		aInstructorDetail.setHobby("Playing with toys");
		aInstructor.setFirstName("Shayann");
		aInstructor.setLastName("Vinoth Kumar");
		aInstructor.setEmail("shayann@gmail.com");
		aInstructor.setInstructorDetail(aInstructorDetail);
		Course tempCourse1 = new Course("Java Developer");
		Course tempCourse2 = new Course("Python");
		aInstructor.add(tempCourse1);
		aInstructor.add(tempCourse2);
		System.out.println("Saving Instructor!!!"+aInstructor);
		System.out.println("Saving Courses!!!"+aInstructor.getCourses());
		appDAO.save(aInstructor);
		System.out.println("Saved!!!");
	}

	private void deleteInstructorDetail(AppDAO appDAO)
	{
		int id=3;
		appDAO.deleteInstructorDetail(id);
		System.out.println("Deleted!!!!");
	}

	private void findInstructorDetailById(AppDAO appDAO)
	{
		int id = 2;
		InstructorDetail tempDetail = appDAO.findInstructorDetailById(id);
		System.out.println("Instructor Detail : "+tempDetail);
		System.out.println("Instructor : "+tempDetail.getInstructor());
	}

	private void deleteInstructor(AppDAO appDAO)
	{
		int theId = 2;
		appDAO.delete(theId);
		System.out.println("Instructor Deleted");
	}

	private void findInstructorById(AppDAO appDAO)
	{
		int theId = 2;
		Instructor tempInstructor = appDAO.findInstructorById(theId);
		System.out.println("Instructor: "+tempInstructor);
		System.out.println("Instructor Details : " + tempInstructor.getInstructorDetail());
	}

	private void createInstructor(AppDAO appDAO)
	{
		Instructor aInstructor = new Instructor();
		InstructorDetail aInstructorDetail =  new InstructorDetail();
		aInstructorDetail.setYoutubeChannel("http://vinothatusa.com/youtube");
		aInstructorDetail.setHobby("Tennis");
		aInstructor.setFirstName("Vinoth");
		aInstructor.setLastName("Kumar");
		aInstructor.setEmail("vinoth@gmail.com");
		aInstructor.setInstructorDetail(aInstructorDetail);
		appDAO.save(aInstructor);
		System.out.println("Saved!");
	}
}
