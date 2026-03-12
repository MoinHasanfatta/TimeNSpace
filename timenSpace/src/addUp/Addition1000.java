package addUp;

public class Addition1000 {

	public static void main(String[] args) {
		System.out.println(addUp(1000));
	}
	static int addUp(int num) {
		int sum =0;
		for(int i=0;i<=num;i++) {
			sum+=i;
		}
		return sum;
	}
}

// O(n) linear time
