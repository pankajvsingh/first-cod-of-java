import java.util.Scanner;

public class Practice12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int b = 3;
		do {
			System.out.println("Java");
		}while(b==0);
		
		
		do {
			System.out.println("Python");
			b--;
		}while(b>=0);
		
	//1	
		System.out.println("---------sum of all natural number from 100 to 1");
		int sum = 0;
		int number = 100;
		do {
			sum+=number;
			number--;
		}while(number >= 1); 
			
		System.out.println("sum of all natural number from 100 to 1 =" + sum);
	
	//2	
		System.out.println("-------even number from 20 go till 2 ---------");
	
		int num = 20;

        do {
            System.out.println("Square of " + num + " is " + (num * num));
            num -= 2; 
        } while (num >= 2);
        
        
     //3
        
       System.out.println("------alphabets A-Z-------");

		char ch;
		ch = 65;
		
		System.out.println("Uppercase Letter:");
		do {
			System.out.print(ch + "");
			ch++;
		}while (ch <=90);
	
		//4
		
		System.out.println("------print 1 to 50-----");
		
		int numbers = 1;
		
		do {
			System.out.println(numbers + "");
			numbers++;
		}while (numbers <= 50);
		
		
		
		
		//user
		
		 Scanner sc = new Scanner(System.in);
	        int choice;
	        int num1, num2, result;

	        do {
	           
	            System.out.println("\n--- Menu ---");
	            System.out.println("1. Add two numbers");
	            System.out.println("2. Subtract two numbers");
	            System.out.println("3. Exit");
	            System.out.print("Enter your choice: ");
	            choice = sc.nextInt();

	            
	            if (choice == 1) {
	                System.out.print("Enter first number: ");
	                num1 = sc.nextInt();
	                System.out.print("Enter second number: ");
	                num2 = sc.nextInt();
	                result = num1 + num2;
	                System.out.println("Result: " + result);
	            } else if (choice == 2) {
	                System.out.print("Enter first number: ");
	                num1 = sc.nextInt();
	                System.out.print("Enter second number: ");
	                num2 = sc.nextInt();
	                result = num1 - num2;
	                System.out.println("Result: " + result);
	            } else if (choice == 3) {
	                System.out.println("Exiting the program...");
	            } else {
	                System.out.println("Invalid choice. Please try again.");
	            }

	        } while (choice != 3);

	        sc.close();
		

	}

}
