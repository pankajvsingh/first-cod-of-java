
public class Practice3 {

	public static void main (String args []) {

		// A) variable name cannot start with digit 
		// b) variable not cannot be keyword
		// c) use only _ as a special word 

		// use snake case 

		char student_attendance = 'p';
		boolean is_student_present = true;

		// camel case 

		char studentAttendance = 'p'; 
		boolean isStudentPresent = false;

		// type casting : conversion of data type

		// 1) widening / implicit typecasting : automaticlly converted

		byte countOfStd = 127;
		short countOfStds = countOfStd;
		System.out.println(countOfStd);


		// 2) Narrowing / explicit : data loss

		int count = 257580949;
		byte countInByte = (byte)count;
		System.out.println("count in int :" + count);
		System.out.println("after conveting into byte :" +countInByte );

		byte pank = 127;
		char panks = (char) pank;
		System.out.println("original byte :" + pank);
		System.out.println("panks :" +  panks);
		System.out.println ("panks char as int :" + (int) panks);



	}
}
