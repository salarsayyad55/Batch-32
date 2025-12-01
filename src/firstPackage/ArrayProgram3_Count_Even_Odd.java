package firstPackage;

public class ArrayProgram3_Count_Even_Odd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {12, 5, 8, 7, 3, 10};
        int even = 0, odd = 0;

        // Normal for loop
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        System.out.println("Even numbers: " + even);
        System.out.println("Odd numbers: " + odd);
    }


	

}
