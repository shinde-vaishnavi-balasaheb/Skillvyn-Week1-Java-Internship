class student
{
   String name;
int id;
String course;
//constructor
student(String name,int id,String course)
{
this.name=name;
this.id=id;
this.course=course;
}
void displayDetails()
{

  System.out.println("student name: "+name);
System.out.println("student id: "+id);
System.out.println("student course: "+course);
}
}
public class constructorTask
{
public static void main(String[] args)
{
   student s1=new student("Vaishnavi",12,"Computer Science");
s1.displayDetails();
}
}
