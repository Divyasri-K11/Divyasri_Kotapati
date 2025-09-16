
import java.util.Collections;
import java.util.Random;

public class RandomString {

	public static void main(String[] args) {
		
		String s = "IamgoingtoAmerica";
		String s1 = "IAMGOINGTOAMERICA";
		String s2 = "1234567891011121";
		
		String alphanumeric = s+s1+s2;
		System.out.println("Original Alphanumeric String is: " +alphanumeric);
		
		StringBuilder sb = new StringBuilder();
		
		Random random = new Random();
		
		int len = 16;
		
		for(int i=0; i<len; i++)
		{
			int index = random.nextInt(alphanumeric.length());
			
			char randomChar = alphanumeric.charAt(index);
			
			sb.append(randomChar);
		}
		
		String randomString = sb.toString();
		System.out.println("Random Alphanumeric String is: " +randomString);
		}
	}
