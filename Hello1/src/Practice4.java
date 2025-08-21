
public class Practice4 {

	public static void main (String args[]) {

		// Arethmetic : + , - , *

		for	(int i = 0 ; i<=5; i++)

		{
			System.out.println(i);
		}

		// Relational/ comparison operator: compare two operands

		// <> <= 

		int	a = 200;
		int	b = -400;

		System.out.println(a<b);
		System.out.println(a>b);
		System.out.println(a<=b);
		System.out.println(a>=b);
		System.out.println(a!=b);

		// Assignment operators: = , +=, -=, /=, %=
		//add 5 to a
		
		a += 5;
		System.out.println(a);
		
		a -= 5;
		System.out.println(a);
		
		a /= 5;
		System.out.println(a);
		
		a %= 5;
		System.out.println(a);
		
		
		//logical operators  and &&, or | , not ! for decision making
		
		
		System.out.println(true&&true);
		System.out.println(true|true);
		System.out.println(!true);
		System.out.println(4 << 1);
		
 	}


}
