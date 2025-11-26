package firstPackage;

public class ArrayProgram2_Maximum_Minimum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       
		 int[] arr = {25, 5, 40, 10, 15};
	        int max = arr[0];  // assume first element is max
	        int min = arr[0];  // assume first element is min

	        // Normal for loop
	        for (int i = 1; i < arr.length; i++) {  
	            if (arr[i] > max) {
	                max = arr[i];
	            }
	            if (arr[i] < min) {
	                min = arr[i];
	            }
	        }

	        System.out.println("Max = " + max);
	        System.out.println("Min = " + min);
	    }
	}

