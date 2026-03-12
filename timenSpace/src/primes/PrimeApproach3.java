package primes;

public class PrimeApproach3 {

	public static void main(String[] args) {
		int n = 40;
		for(int i=2;i<=n;i++) {
			System.out.println(i + " - "+ prime(i));
		}

	}
	static boolean prime(int num) {
		// 40 = 6.67
		int c=2;
		while(c*c<=num) {
			if(num%c==0) {
				return false;
			}
			c++;
		}
		return true;
		
	}

}

// 40 = 1 × 40
// 40 = 2 × 20
// 40 = 4 × 10
// 40 = 5 × 8
// √40 ≈ 6
// Check divisibility till √n
// 2 3 4 5 6 | 7 8 9 10 ...
// Time Complexity = O(n√n)
// Space O(1)


//“Math saved half our CPU.”
