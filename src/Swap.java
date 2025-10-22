//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Swap {
    public static void main(String[] args) {
/*  Using temp variable:
        int a=5, b=10;
        int temp=a;
        a=b;
        b=temp;

        System.out.println("After swap a value"+" "+ a +" b value"+" "+ b); */

        // Using 2 variables

        int a=10;
        int b=5;

        a=a+b;
        b=a-b;
        a=a-b;

        System.out.println("The value after swapping- a= "+a +" b = "+ b);



    }
}