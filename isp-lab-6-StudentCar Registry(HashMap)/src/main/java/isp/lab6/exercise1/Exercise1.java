package isp.lab6.exercise1;

public class Exercise1 {
    public static void main(String[] args) {
        StudentManager studentManager = new StudentManager();
        Student student1 = new Student("Ion", 1);
        Student student2 = new Student("Gigel", 2);
        Student student3 = new Student("Petru", 3);

        student1.add_grades("Math",23);
        student1.add_grades("Music",100);
        student1.add_grades("English",100);
        studentManager.addStudent(student1);

        student2.add_grades("Math",86);
        student2.add_grades("Music",95);
        student2.add_grades("English",45);
        studentManager.addStudent(student2);

        student3.add_grades("Math",100);
        student3.add_grades("Music",100);
        student3.add_grades("English",100);
        studentManager.addStudent(student3);

        studentManager.updateInfoStudent(student2,"Gogu",2);
        student2.add_grades("Math",56);

        studentManager.displayStudents();
        studentManager.removeStudent(student2);
        studentManager.displayStudents();

        System.out.println("Average grade of Gogu: "+student2.getAverage() );
    }
}

