
//import java.util.HashMap;
	import java.util.HashSet;
	//import java.util.Scanner;
	import java.util.Set;

	public class DuplicatesTwoStringArrays {
		
		public static void main(String[] args) {
			
			String[] s1 = {"Alice", "Bob", "Charlie", "David", "Alice"};
			String[] s2 = {"Bob", "David", "Eve", "Alice"};
			
			Set<String> uniqueNames = new HashSet<>();
			Set<String> duplicateNames = new HashSet<>();
			
			for(String name:s1)
			{
				if(!uniqueNames.add(name))
				{
					duplicateNames.add(name);
				
			}
			}
			
			for(String name:s2)
			{
				if(!uniqueNames.add(name))
				{
					duplicateNames.add(name);
				
			}
			}
			
			System.out.println("Duplicate names: " + duplicateNames);
			
			
			
			
		}

	}