package isp.lab6.exercise1;

import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private List<Student> students;
    public StudentManager(){
        students=new ArrayList<>();
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public void addStudent(Student student){
        students.add(student);
    }
    public void removeStudent(Student student){
        students.remove(student);
    }
    public void updateInfoStudent(Student student,String name,int id_student){
       if(students.contains(student)){
           student.setName(name);
           student.setId_student(id_student);
       }
       else{
           System.out.println("Student is not found!");
       }
    }
    public void displayStudents() {
        for (Student student : students) {
            System.out.println(student);
        }
    }
}
