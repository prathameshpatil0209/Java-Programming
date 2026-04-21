import java.util.Scanner;
class two_num_swap
{
public static void main(String []args)
{
Scanner s = new Scanner(System.in);
System.out.println("Enter value a and b");
double a= s.nextDouble();
double b= s.nextDouble();
System.out.println("The value of a :"+a+"The value of b :"+b);
double temp=a;
a=b;
b=temp;
System.out.println("The After swap  value of a :"+a+"The value of b :"+b);


}
}