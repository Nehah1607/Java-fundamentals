public class MatrixPrintng {
    public static void main(String[] args) 
    {
        for(int i=1;i<=3;i++) //1 to 3
        {
            for(int j=1 ;j<=3;j++)//1 to 3  but three times(9 rounds)
            {
                System.out.print("(" +i+ " , " +j+")" );
            }
            System.out.println();
        }
        
    }
    
}
