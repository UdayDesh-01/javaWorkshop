public class StringTest
{
	public static void main(String args[])
	{
		String str1 = "Eshwaree";  // pool
		String str2 = "Eshwaree";
		String str3 = "Eshw";
		String str4 = "aree";
		String str5 = str3 + str4;
		String str6 = new String ("Eshwaree"); //Heap

		if(str1 == str5)
		{
			System.out.println("equal");
		}
			else
			{
				System.out.println("Not equal");
			}
		if(str1.equals(str6))
		{
			System.out.println("Equal");
		}



	}
}



// same :- ==
// Equality :- =(Equals).