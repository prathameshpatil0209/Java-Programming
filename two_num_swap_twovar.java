import java.util.Scanner;
class two_num_swap_twovar
{
public static void main(String []args)
{
Scanner s = new Scanner(System.in);
System.out.println("Enter value a and b");
double a= s.nextDouble();
double b= s.nextDouble();
System.out.println("The value of a :"+a+"The value of b :"+b);
a=a+b;
b=a-b;
a=a-b;
System.out.println("The After swap  value of a :"+a+"The value of b :"+b);


}
}