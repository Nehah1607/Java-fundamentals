//passing different data types seperately using var args
public class varAgrs2 
{ 
    static  void student(String name, int age, int ...marks)
    {
         System.out.println(name);
         System.out.println(age);
         for (int m:marks)
         {
            System.out.println(m+" ");
         }
    }

    public static void main(String[] args) 
    {
        student("Rohith",2,70,80,90);
        student("Amith" ,22 ,65,75);
    }
}
