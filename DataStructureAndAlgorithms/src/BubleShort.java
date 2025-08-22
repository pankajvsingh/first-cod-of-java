
import java.util.Scanner;
public class BubleShort{
	public static void main(String[] args) {;
	Scanner obj1 =new Scanner (System.in) ;
	
	
	try{
		System.out.println("enter numerator :");
		int a=obj1.nextInt();
		System.out.println("enter denomentor :");
		int b=obj1.nextInt();
		
	System.out.println(a/b);
	}catch(Exception e) {
		System.out.println("any number divde by zero is infinity");
	}
	System.out.println("logic");
}}