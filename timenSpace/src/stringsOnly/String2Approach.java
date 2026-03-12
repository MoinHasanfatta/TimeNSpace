package stringsOnly;

public class String2Approach {

	public static void main(String[] args) {
		String s = "students";
		int n = s.length();
		char[] result = new char[n];
		for(int i=0;i<n;i++) {
			result[i] = s.charAt(n -1 - i);
			
		}
		System.out.println(new String(result));

	}

}

// Time complexity O(n)
// Space complexity O(n)
