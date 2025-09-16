import java.util.Arrays;

public class ReverseString {

	public static void main(String[] args) {
		
		String s = "Iam going to the America", s1="";
		System.out.println("Original String: " +s);
		int len = s.length();
		for(int i = 0; i<len; i++)
		{
			char ch = s.charAt(i);
			s1 = ch+s1;
			System.out.println("Reversed String:" +s1);
		}

	}

}

