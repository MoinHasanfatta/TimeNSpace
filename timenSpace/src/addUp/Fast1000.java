package addUp;

public class Fast1000 {

	public static void main(String[] args) {
		System.out.println(addUp(1000));
	}	
	static int addUp(int n) {
		int sum = n *(n + 1)/2;
		return sum;
	}

}
// O(1) constant time