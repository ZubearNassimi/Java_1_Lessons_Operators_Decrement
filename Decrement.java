package Lessons.Operators;

public class Decrement {
    public static void main(String[]args){
        int i=10;
        int j=20;
        System.out.println("i = "+ i);
        System.out.println("i++ = " + i++); //post increment operator means using operator after the variable
        System.out.println("i = "+ i);
        System.out.println("i-- = " + i--); //post decrement operator means using operator after the variable
        System.out.println("i = "+ i);
        System.out.println("++i = " + ++i); //pre increment operator means using operator after the variable

        System.out.println("++j = " + ++j); //pre increment operator means using operator before variable
        System.out.println("--j = " + --j); //pre decrement operator

        int x=1;
        int y=1+x++;
        System.out.println ("y= "+y); //y=1+1 but value of x now store as 2 in memory
        System.out.println ("x= "+x);


    }
}
