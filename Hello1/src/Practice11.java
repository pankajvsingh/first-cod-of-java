
public class Practice11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("-----------for loop-------------");

		for (int i=1; i<=10; i++) {
			System.out.println(29 +"x" + i +"="+ 29*i);
		}

		System.out.println("---------small char-------");

		for (char c='a'; c<='z'; c++) {
			System.out.print(c);
		}

		System.out.println("---------1 to 50----------");
		for  (int i=1;  i<=50; i++) {

			System.out.print(i);
		}

		// print even to odd number from 1 to 100
		for (int i= 1; i<=100 ; i++) {
			if (i % 2 == 0) {
				System.out.println(i + "is Even");
			}else {
				System.out.println(i + "is odd");
			}
		}

		//print sum of even and odd number
		int sumEven = 0;
		int sumOdd = 0;

		for (int i =1 ; i<=100; i++) {
			if (i % 2 == 0) {
				sumEven += i;
			}else {
				sumOdd +=i;
			}

		}
		System.out.println("Sum of Even number from 1 to 100 =" + sumEven);
		System.out.println("Sum of odd number from 1 to 100 =" + sumOdd);

		// find the sum of all natural number from 100 to 1
		int sum = 0;
		for (int i = 100; i>=1; i--) {
			sum += i;
		}
		System.out.println("sum of all natural number from 100 to 1 =" + sum);

		// find the square

		for(int i = 20; i>=2; i--) {
			int square = i*i;
			System.out.println("square of " + i + "is:"+ square);
		}
		
		

	}

}