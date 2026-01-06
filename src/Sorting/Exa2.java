package Sorting;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Student implements Comparable<Student>{
    private String name;
    private double gpa;

    public Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", gpa=" + gpa +
                '}';
    }

    @Override
    public int compareTo(Student o) {
        return Double.compare(o.getGpa(),this.getGpa());
    }
}

// Comparator example
public class Exa2 {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Charlie",3.5));
        students.add(new Student("Alice",3.5));
        students.add(new Student("Bob",3.7));
        students.add(new Student("Mark",4.5));

        // predefined method
        Comparator<Student> comparing = Comparator.comparing(Student::getGpa)
                .reversed() //for desc
                .thenComparing(Student::getName);
        students.sort(comparing);

        // hard coded
//        students.sort((o1,o2)-> {
//            if (o2.getGpa()- o1.getGpa() > 0){
//                return 1;
//            } else if (o2.getGpa()- o1.getGpa() < 0) {
//                return -1;
//            }else {
//                return 0;
//            }
//        });
        System.out.println(students);

    }
}
