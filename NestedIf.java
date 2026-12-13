public class NestedIf 
{
    public static void main(String[] args) 
    {
        int age = 20;
        int height =170;
        boolean medicalFit =true;
        boolean physicalPassed =true;
        if(age>=18)
        {
            if(medicalFit)
            {
                if (physicalPassed)
                {
                    System.out.println("Selected");
                }
            }
        }
    }
}
