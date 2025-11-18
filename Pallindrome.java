class Pallindrome
{
	public static void main(String[] args) 
	{
		String str = "madam";
		String result = "";

		for(int i = str.length()-1 ; i>=0 ; i--)
		{
			result = result + str.charAt(i);
	}

	if(str.equals(result))
		{
         System.out.println(" The given string is pallindrome");
		}

		else{
			System.out.println("The given string is not a pallindromme");
		}
}

}
