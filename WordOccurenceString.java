import java.util.HashMap;

public class WordOccurenceString {

	public static void main(String[] args) {
		
		String s = "Iam going to the America";
		HashMap<String, Integer> hashMap = new HashMap<>();
		String[] s1 = s.split(" ");
		for(String s2 : s1)
		{
			if(hashMap.containsKey(s2))
				
				
				
				hashMap.put(s2,  hashMap.get(s2) + 1);
				else hashMap.put(s2, 1);
		}
			System.out.println(hashMap);
		
	}

}


