public class BitwiseOperators {
    public static void main(String[] args) {
        int x =10; //1010
        int y = 6; //0110  output:0010 //2

        System.out.println("AND: "+(x & y));
        System.out.println("OR: "+(x | y));
        System.out.println("XOR: "+(x ^ y));
        System.out.println(~x);
        System.out.println( ~y);

        //shifting
        System.out.println("shifting");
        System.out.println("Left shift by 1 :"+(x <<1)); //20
        System.out.println("Left shift by 2 :"+(x <<2));//40
        System.out.println("Right shift by 1 :"+(x >>1));//5
        System.out.println("Right shift by 2 :"+(x >>2));//2
         
        //unsigned right shift
        System.out.println("Unsigned right shift");

        int z = -10;
        byte b = -10;

        System.out.println("signed right shift by 1 :"+(z >>1));//-5
        System.out.println("unsigned right shift by 1 :"+(z >>>1));
        // System.out.println(String.format("%s",Integer.toBinaryString(z)));

        System.out.println("Unsigned right shift by 1 :"+(byte)(b>>1));
        System.out.println("Unsigned right shift by 1 :" +(b>>>1));
       
    }
    
}
