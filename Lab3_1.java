package pac2;

class NameException extends Exception {
    NameException(String msg) {
        super(msg);
    }
}
 
public class Lab3_1 {
    static void validate(String first, String last) throws NameException {
        if (first == null || first.trim().isEmpty() ||
            last == null || last.trim().isEmpty()) {
            throw new NameException("First name or Last name cannot be blank");
        }
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        try {
		            validate("Rishika", "");
		            System.out.println("Valid Name");
		        } catch (NameException e) {
		            System.out.println(e.getMessage());
		        }
		    }
	
}
		 
	

