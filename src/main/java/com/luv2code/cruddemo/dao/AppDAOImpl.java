package com.luv2code.cruddemo.dao;

import com.luv2code.cruddemo.entity.Course;
import com.luv2code.cruddemo.entity.Instructor;
import com.luv2code.cruddemo.entity.InstructorDetail;
import com.luv2code.cruddemo.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AppDAOImpl implements AppDAO
{

    private EntityManager theEntityManager;

    @Autowired
    public AppDAOImpl(EntityManager aEntityManager)
    {
        this.theEntityManager = aEntityManager;
    }

    @Transactional
    @Override
    public void save(Instructor theInstructor)
    {
        theEntityManager.persist(theInstructor);
    }

    @Override
    public Instructor findInstructorById(int id)
    {
        Instructor aInstructor = theEntityManager.find(Instructor.class,id);
        return aInstructor;
    }
    @Transactional
    @Override
    public void delete(int id)
    {
        Instructor tempInstructor = theEntityManager.find(Instructor.class,id);
        List<Course> courses = tempInstructor.getCourses();
        for(Course tempCourse:courses)
        {
            tempCourse.setInstructor(null);
        }
        theEntityManager.remove(tempInstructor);
    }

    @Override
    public InstructorDetail findInstructorDetailById(int id)
    {
        InstructorDetail instructorDetail= theEntityManager.find(InstructorDetail.class,id);
        return instructorDetail;
    }
    @Transactional
    @Override
    public void deleteInstructorDetail(int id)
    {
        InstructorDetail tempDetail = theEntityManager.find(InstructorDetail.class,id);
        tempDetail.getInstructor().setInstructorDetail(null);
        theEntityManager.remove(tempDetail);
    }

    @Override
    public List<Course> findCoursesForInstructor(int id)
    {
        TypedQuery<Course> typedQuery = theEntityManager.createQuery(
                " from Course where instructor.id =: data",Course.class);
        typedQuery.setParameter("data",id);
        List<Course> listCourses = typedQuery.getResultList();
        return listCourses;
    }

    @Override
    public Instructor findInstructoryIdJoinFetch(int id)
    {
        TypedQuery<Instructor> query = theEntityManager.createQuery(
                "select i from Instructor i join fetch  i.courses join fetch i.instructorDetail where i.id=:data",Instructor.class
        );
        query.setParameter("data",id);
        Instructor tempInstructor = query.getSingleResult();
        return tempInstructor;


    }
    @Transactional
    @Override
    public void updateInstructor(Instructor instructor)
    {
        theEntityManager.merge(instructor);
    }
@Transactional
    @Override
    public void updateCourse(Course course)
    {
theEntityManager.merge(course);
    }

    @Override
    public Course findCourseById(int id)
    {
        Course tempCourse = theEntityManager.find(Course.class,id);
        return tempCourse;
    }
@Transactional
    @Override
    public void deleteCourseById(int id)
{
    Course tempCourse = theEntityManager.find(Course.class,id);
        theEntityManager.remove(tempCourse);
    }

    @Transactional
    @Override
    public void saveCourse(Course course)
    {
        theEntityManager.persist(course);
    }

    @Override
    public Course findCourseAndReviewByCourseId(int id)
    {
    TypedQuery<Course> query = theEntityManager.createQuery("select c from Course c join fetch " +
            "c.reviewsList where c.id=:data", Course.class);
    query.setParameter("data",id);
    Course tempCourse = query.getSingleResult();
    return tempCourse;
    }

    @Override
    public Course findCourseAndStudentByCourseId(int id)
    {
        TypedQuery<Course> query = theEntityManager.createQuery(
                "select c from Course c join fetch c.students where c.id=:data", Course.class
        );
        query.setParameter("data",id);
        Course tempCourse = query.getSingleResult();
        return tempCourse;
    }

    @Override
    public Student findStudentAndCourseByStudentId(int id)
    {
        TypedQuery<Student> query = theEntityManager.createQuery(
                "select s from Student s join fetch s.courseList where s.id=:data", Student.class
        );
        query.setParameter("data",id);
        Student tempStudent = query.getSingleResult();
        return tempStudent;

    }
@Transactional
    @Override
    public void updateStudent(Student stu)
{
    theEntityManager.merge(stu);
    }
@Transactional
    @Override
    public void deleteStudent(int id)
    {
        Student stu = theEntityManager.find(Student.class,id);
        if(stu!=null)
        {
            List<Course> courses = stu.getCourseList();
            if(courses!=null)
            {
                for(Course tempCourse:courses)
                {
                    tempCourse.getStudents().remove(stu);
                }
            }
        }
        theEntityManager.remove(stu);
    }
}
