import java.util.Scanner;
class con_kilo_mile{
public static void main(String []args)
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter any number");
double a= sc.nextDouble();
double b= a*0.621371;
System.out.println("The km "+a+" is converted to miles as :"+b);
}}