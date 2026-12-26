class student
{
   String name;
int id;
String course;

void displayDetails()
{

  System.out.println("student name: "+name);
System.out.println("student id: "+id);
System.out.println("student course: "+course);
}
}
public class classObjectTask
{
public static void main(String[] args)
{
   student s1=new student();
s1.name="Vaishnavi";
s1.id=10;
s1.course="Computer Science";
s1.displayDetails();
}
}
