import java.util.ArrayList;
import java.util.Scanner;

class student
{
    private String name;
    private int age;
    private String course;
    //constructor
    student(String name,int age,String course)
    {
        this.name=name;
        this.age=age;
        this.course=course;
    }
    void displayDetails()
    {
        System.out.println("Name: "+name);
        System.out.println("Age:="+age);
        System.out.println("Course: "+course);
    }
}
public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<student> students=new ArrayList<>();
        int choice;
        do
        {
            System.out.println("/n =========Student Details===========");
            System.out.println("1.Add Student");
            System.out.println("2.View Students");
            System.out.println("3.Exit");
            System.out.println("Enter your choice: ");
        choice=sc.nextInt();
    sc.nextLine();
switch (choice)
 {
    case 1:
        System.out.println("Enter Student Name: ");
        String name=sc.nextLine();
        System.out.println("Enter Student age: ");
        int  age=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Student course: ");
        String course=sc.nextLine();
        students.add(new student(name, age, course));
        System.out.println("Student added sucessfully");
        
        break;
    case 2:
        if(students.isEmpty())
        {
            System.out.println("No students Found");
        }
        else
        {
            for(student s:students)
            {
                s.displayDetails();
                System.out.println("----------------------------------");
            }
        }
        break;
    case 3:
        System.out.println("Thank you! Exiting....");
        break;
    default:
        System.out.println("Invalid Choice ");
        break;
}     
  } while (choice!=3);
  sc.close();

    }
}
