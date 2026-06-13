package sowjanya1;

public class pattern {
	   public static void main(String[] args) {
	        int rows = 5; // Number of rows in the triangle

	        for (int i = 1; i <= rows; i++) {
	            // Print stars
	            for (int j = 1; j <= i; j++) {
	                System.out.print("*");
	            }
	            // Move to the next line after printing each row
	            System.out.println();
	        }
	    }
	}
