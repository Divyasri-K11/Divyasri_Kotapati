
public class RemoveNegativeNumbers {

	public static void main(String[] args) {
		
		int[] nums = {3,2,4};
		int target = 6;
		int len = nums.length;
		for(int i=0; i<len-1; i++)
		{
			for(int j=i+1; j<len; j++)
			{
				
				if(nums[i]+nums[j]==target)
				{
					return;
				}
			}
			System.out.println(nums);
		}
		

	}

}
