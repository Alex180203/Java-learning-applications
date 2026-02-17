package isp.lab6.exercise1;

import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class TestExercise1 {
    @Test
    public void TestAdd(){
        StudentManager studentManager=new StudentManager();
        Student student1=new Student("Ion",1);
        studentManager.addStudent(student1);

        List<Student> studentList=studentManager.getStudents();

        Assert.assertTrue(studentList.contains(student1));
    }
    @Test
    public void TestRemove(){
        StudentManager studentManager=new StudentManager();
        Student student1=new Student("Marius",1);

        studentManager.removeStudent(student1);

        List<Student>studentList=studentManager.getStudents();
        Assert.assertFalse(studentList.contains(student1));
    }
    @Test
    public void TestAvg(){
        StudentManager studentManager=new StudentManager();
        Student student1=new Student("Ion",1);

        student1.add_grades("Math",23);
        student1.add_grades("Music",100);
        student1.add_grades("English",100);

        double grades=(23+100+100)/3.0;
        Assert.assertEquals(grades,student1.getAverage(),0.01);

    }
    @Test
    public void TestUpdate(){
        StudentManager studentManager=new StudentManager();
        Student student1=new Student("Papi",1);

        studentManager.addStudent(student1);
        studentManager.updateInfoStudent(student1,"Marcel",1);
        List <Student> students=studentManager.getStudents();

        Assert.assertEquals("Marcel",student1.getName());
    }
}
