import java.util.Scanner;

public class SI {
public static void main(String[] args)
{
    double p, r,t;
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Principal");
    p=sc.nextDouble();
    System.out.println("Enter Rate");
    r= sc.nextDouble();
    System.out.println("Enter Time");
    t= sc.nextDouble();

    Double SI= (p*r*t)/100;
    System.out.println(SI);
}
}
