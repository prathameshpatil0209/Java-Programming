import java.util.Scanner;
class two_num_div
{
public static void main(String []args)
{

Scanner sc = new Scanner(System.in);
System.out.println("Enter the dividend  :");
double a = sc.nextDouble();

System.out.println("Enter the divisor  :");
double b = sc.nextDouble();
double c= a/b;
System.out.println("The division is :"+c);
sc.close();

}}