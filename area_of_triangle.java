import java.util.Scanner;
class area_of_triangle{

public static void main(String []args)
{
Scanner s = new Scanner(System.in);
System.out.println("Enter the base of triangle ");
double base=s.nextDouble();
System.out.println("Enter the heigth of triangle ");
double height=s.nextDouble();
double a= 0.5*(base*height);
System.out.println("The Division is "+a);


}
}