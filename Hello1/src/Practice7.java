
public class Practice7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//equality - to check equality of 2 string

		var	add = "Shubham";
		var sub =  "Pankaj";

		{
			System.out.println (add.equals(sub));


			add = "PaNkAj";
			sub = "Pankaj";

			System.out.println (add.equalsIgnoreCase(sub));

			add = "xyz";
			sub = "abc";
			System.out.println(add.compareTo(sub));
			
			//Replace - to replace to   char/word 
			
			add="hello  I am pankaj ani I am learning Java";
			System.out.println(add.replace("a","dum"));
			
			//split
			add = "Apple,Cherry,Grapes,Melons";
			String[]splt = add.split(",");
			for (String s : splt) {
				System.out.println(s);
			}

		}


	}

}
