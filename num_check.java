import java.util.Scanner;
class num_check
{
public static void main(String []args)
{
Scanner sc  = new Scanner (System.in);
System.out.println("Enter any number ");
double a = sc.nextDouble();
if (a>0){
	System.out.println(a+" is Positive number");

}else if (a==0){
	System.out.println(a+" is equal to zero  ");
}
else {
	System.out.println(a+"is negative number"); 	
}}
}