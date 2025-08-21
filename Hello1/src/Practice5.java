
public class Practice5 {

	public static void main (String args []) {

		var add = "Hello , I am learning java";
		{
			System.out.println(add);	

			//operation with string (+,-,*,/)

			add+= "Pankaj";
			System.out.println(add);


			// length of string- count of total characters in a string
			System.out.println(add.length());

			System.out.println(add.indexOf('o'));
			System.out.println(add.indexOf("Hello"));
			System.out.println(add.lastIndexOf('g'));
			System.out.println(add.lastIndexOf('l'));

			// charAt - to know the char at specefic index

			System.out.println(add.charAt(21));

			//startwith and endwith: to check starting and endng 
			System.out.println(add.startsWith("am"));
			System.out.println(add.startsWith("Hello"));
			System.out.println(add.endsWith("Pankaj"));

			// trim : to remove extra spaces / leading and trailing
			add= "            hello ,world        ";
			System.out.println(add);
			System.out.println(add.trim());
			
			

			


		}

	}


}
