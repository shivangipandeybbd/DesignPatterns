import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

public class BankAccount {

    int balance;
    BankAccount(int b)
    {
        balance=b;
    }

    int getBalance()
    {
        return balance;
    }
  final   Lock lock=new ReentrantLock();
    public   void withdraw(int amount)  {
       try {
           if (lock.tryLock(1000, TimeUnit.MILLISECONDS)) {
               System.out.println(Thread.currentThread().getName() + ",before," + balance);
 try {
     if (balance >= amount) {
         try {
             Thread.sleep(1000);
         } catch (InterruptedException e) {
             throw new RuntimeException(e);
         }
         balance = balance - amount;
         System.out.println(Thread.currentThread().getName() + "," + balance);
     }
 }
 finally {

         lock.unlock();

 }

           }
       } catch (Exception e) {

       }

    }
    public  void deposit(int amount)
    {
        balance+=amount;
    }
}


class Student {
    private int id;
    private String name;
    private String dept;
    private double marks;

    public Student(int id, String name, String dept, double marks) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.marks = marks;
    }

    public double getMarks() {
        return marks;
    }

    public String getDept() {
        return dept;
    }

    public String getName() {
        return name;
    }


    @Override
    public String toString() {
        return name + " (" + marks + ")";
    }

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student(1, "Amit", "IT", 92.5),
                new Student(2, "Neha", "HR", 88.0),
                new Student(3, "Rohit", "IT", 92.5),   // same marks as Amit → tie case
                new Student(4, "Sneha", "Finance", 95.0), // overall topper
                new Student(5, "Rahul", "HR", 78.0)
        );

        Student s=students.stream().max(Comparator.comparingDouble(Student::getMarks)).orElse(null);
        System.out.println(s);

        OptionalDouble marks=students.stream().mapToDouble(Student::getMarks).max();
        List<Student> slist=students.stream().filter(s1->s1.getMarks() ==marks.getAsDouble()).toList();
    Map<String,Student> stu=    students.stream().collect(Collectors.groupingBy(Student::getDept,Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingDouble(Student::getMarks)), Optional::get)));
        System.out.println(stu);
     //   Map<String,Optional<Student>> stu1=    students.stream().collect(Collectors.groupingBy(Student::getDept,Collectors.maxBy(Comparator.comparingDouble(Student::getMarks)));
        String dept = students.stream()
                .collect(Collectors.groupingBy(
                        Student::getDept,
                        Collectors.averagingDouble(Student::getMarks)
                ))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .get()
                .getKey();

        Map<String, List<Student>> toppers =
                students.stream()
                        .collect(Collectors.groupingBy(Student::getDept))
                        .entrySet().stream()
                        .collect(Collectors.toMap(
                                Map.Entry::getKey,
                                e -> {
                                    double max = e.getValue().stream()
                                            .mapToDouble(Student::getMarks)
                                            .max().orElse(0);

                                    return e.getValue().stream()
                                            .filter(s1 -> s1.getMarks() == max)
                                            .toList();
                                }
                        ));
    }
}
