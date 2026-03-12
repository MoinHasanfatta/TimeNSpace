package stringsOnly;

public class String1Approach {

	public static void main(String[] args) {
     String og = "students";
     String rev = "";
     for(int i=og.length()-1;i>=0;i--) {
    	 rev += og.charAt(i);
     }
     System.out.println("Original "+ og);
     System.out.println("Reverse "+ rev);

	}

}

// time = O(n2) for larger strings
// space = O(n)
