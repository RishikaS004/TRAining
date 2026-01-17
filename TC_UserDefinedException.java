package pac2;

import java.util.Scanner;

class AgeException extends Exception{
	private int age;
	AgeException(int a){
		this.age=a;
	}
	
	public String toString() {
		return age+"is invalid age";
	}
}

class emp{
	String name;
	int age;
	
	void getempdetails() {
		System.out.println("Enter Your Name:");
		Scanner sc=new Scanner(System.in);
		name=sc.next();
		System.out.println("Enter Your Age:");
		age=sc.next();
		
		if(age<16) {
			throw new AgeException(age);
		}
		
	}
}

public class TC_UserDefinedException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		emp obj=new emp();
		obj.getempdetails();
	}

}
