
public class Practice9 {

	public static void main (String args []) {

		String phoneBrand = "iphone";
		double phoneCost = 49000.00;

		if(phoneBrand.equalsIgnoreCase("iphone")&& phoneCost < 50000.00) {
			System.out.println("Congratulation  you can buy this"  +  phoneBrand + ".");
		}else {
			System.out.println("this phone does not meet the purchase criteria.");
			if(!phoneBrand.equalsIgnoreCase("iphone")) {
				System.out.println("Reason : the brand is not iphone.");
			}
			if(phoneCost >= 50000.00) {
				System.out.println("Reason: the cost is 50,000 or more.");
			}
		}

		//Switch Statement

		//Switch : multiple condition 

		int dayNumber =3;
		switch(dayNumber) {
		case 1 :
			System.out.println("Monday");
			break;

		case 2 : 
			System.out.println("Tuesday");
			break;

		case 3 :
			System.out.println("Wednesday");
			break;

		case 4 : 
			System.out.println("Thursday");
			break;

		case 5 : 
			System.out.println("Friday");
			break;

		case 6 : 
			System.out.println("Sat");
			break;

		case 7 : 
			System.out.println("Sunday");
			break;

		default:
			System.out.println("pls use day number from [1 to 4] only");
		}



		char vowel = 'b';
		switch(vowel) {
		case 'a' , 'e' , 'i' , 'u':
			System.out.println("a,e,i,o,u are vowels");
		break;
		default:
			System.out.println("consonants");
		}


		//jump ststement : manage the execution based on condition
		// break , continnue and return (functions/method)
		//break : stop / terminate the block /loop/body

		//loops: continuos execution,range
		// for , while , do while
		// for - when range is know eg multiplication table 1 till 10 -> 5 x 1 = 5..  5 x 10 = 50
		//do while

	}
}

