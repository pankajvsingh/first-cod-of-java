
public class Practice8 {
	public static void main (String args []) {


		// a command or a task
		// types:

		// 1) declartive statement:

		int age ;
		String name;

		// 2) Assignment statement 

		age = 19;
		name = "Pankaj";
		{
			System.out.println(name+ " " +age);


			//3)expression : 
			int add = 3 + 19; //expression ca

			// *4) Control Flow Statement :
			// a ) Conditional 

			// votikng age : age should be greater than 18
			age = 18;
			if(age > 18) {
				System.out.println("Eligible for voting");
			}else {
				System.out.println("Cannot vote");
			}

			int i = 1;
			if(i>0) {
				System.out.println("the student is present");
			}else {
				System.out.println("the student is absent");
			}

			int a = -1;
			if(a>1) {
				System.out.println("the number is positive");
			}else {
				System.out.println("the number is negative");
			}


			//Condition : age >= 18 , citizen of India

			age  = 18;
			String citizen = "india";
			if(age>=18 & citizen.equals("india")) {
				System.out.println("accepted");
			}else{
				System.out.println("rejected");


				//	if(condition1) {
				//logic body if condition1 is true
				//	}else if (condition2) {
				//logic body if condition2 is true
				//	}else if (condition3) {
				//logic body if condition3 is true
				//	}else {

				//if none of the condition above satisfied


				int e = 10;
				int b = 20;
				int c ;
				char op ='+';

				if (op == '+') {
					c = e+b;
					System.out.println("Addition of a and b is :" + c);
				}else if (op == '-') {
					c= e-a;
					System.out.println("Subtraction of a and b is :" +c);
				}else if (op == '*') {
					c = e*b;
					System.out.println("Multiplication of a and b is :" +c);
				}else if (op == '/') {
					c = e/b;
					System.out.println("Divide of a and b is :" + c);
				}else
				{
					System.out.println("use from the given expression");
				}



			}





		}	

	}


}
