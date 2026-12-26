public class methodTask {
    void displayMessage()
    {
        System.out.println("Welcome to Skillvyn Tech!");
    }
    int add(int a,int b)
    {
        return a+b;
    }
    void displayDetails(String name)
    {
        System.out.println("Student name: "+name);
    }
    public static void main(String[] args) {
        methodTask m1=new methodTask();
        m1.displayMessage();
        int result=m1.add(10,20);
      System.out.println("Addition of two numbers: "+result);
      m1.displayDetails("Vaishnavi Shinde");
    }
}
