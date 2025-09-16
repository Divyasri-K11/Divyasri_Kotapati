
public class PalindromeNumber {

	public static void main(String[] args) {
		int n=454, temp, sum=0, r;
		temp=n;
		while(n>0)
		{
			r=n%10;
			sum = (sum*10)+r;
			n=n/10;
		}
		if(temp==sum) 
		{
			System.out.println("Palindrome number");
		} else
		{
			System.out.println("Is not a Palindrome number");
		}
		

	}

}
