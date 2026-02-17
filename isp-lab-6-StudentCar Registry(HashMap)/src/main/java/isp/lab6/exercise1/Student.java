package isp.lab6.exercise1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Student {
    private String name;
    private int id_student;
    private HashMap<String,Integer> grades=new HashMap<>();

   public Student(String name,int id_student){
       this.name=name;
       this.id_student=id_student;
       this.grades=new HashMap<>();
   }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId_student() {
        return id_student;
    }

    public void setId_student(int id_student) {
        this.id_student = id_student;
    }
    public void add_grades(String subject,int Grade){
       grades.put(subject,Grade);
    }
    public boolean subject(String subject){
       return grades.containsKey(subject);
    }

    public double getAverage(){
        double sum=0;
       if(grades==null){
           System.out.println("There aren't grades!");
            return 0.0;
       }
       else {
           for(double i: grades.values()){
               sum+=i;
           }
       }
       return sum/grades.size();
    }
    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", id_student=" + id_student +
                ", grades=" + grades +
                '}';
    }
}
