package swapping;

public class Swap2 {

	public static void main(String[] args) {
		int a = 10;
		int b = 20;
		System.out.println("Before swap a :"+ a);
		System.out.println("Before swap b :"+ b);

        int temp = a; // step 1
        a = b;        // step 2
        b = temp;     // step 3
		System.out.println("After swap a : "+ a);
		System.out.println("After swap b : "+ b);
		
	}

}
