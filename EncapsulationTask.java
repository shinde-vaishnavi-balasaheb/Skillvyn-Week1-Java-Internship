class student
{
    private String name;
    private int id;
    student(String name,int id)
    {
        this.name=name;
        this.id=id;

    }
    public String getname()
    {
        return name;
    }
    public void setname(String name)
    {
        this.name=name;
    }
    public int  getid()
    {
       return id;
    }
    public void setid(int id)
    {
        this.id=id;
    }
}
    public class EncapsulationTask
    {
        public static void main(String[] args) {
            student s1=new student("Vaishnavi",22);
            s1.setname("Vaishnavi Shinde");
            System.out.println("Student name:"+s1.getname());
            System.out.println("Student id:"+s1.getid());
        }
    }
