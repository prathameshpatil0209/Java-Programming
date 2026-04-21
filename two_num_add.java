import java.util.Scanner;
class two_num_add
{
public static void main(String []args)
{

Scanner sc = new Scanner(System.in);
System.out.println("Enter any two numbers to add :");
double a = sc.nextDouble();
double b = sc.nextDouble();
double c= a+b;
System.out.println("The Sum is :"+c);
sc.close();

}}