package pac2;

public class TC_Multicatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			String str="Hello";
			int a=str.length();
			int b=42/a;
			int c[]= {1};
			c[42]=99;
		}
		
		catch(ArithmeticException e) {
			System.out.println("Divide by zero:"+e.getMessage());
		}
		catch(ArrayIndexBoundException e) {
			System.out.println("ArrayIssue:"+e.getmessage());
		}
		finally {
			System.out.println("finally");
		}
		
		System.out.println("After try catch");
	}


}
