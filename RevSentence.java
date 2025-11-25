class RevSentence 
{
	public static void main(String[] args) 
	{
		String str = "How are you";
		String[] s1 = str.split(" ");
		String result = "" ;

		for (String w : s1 )
		{
           String rev = "" ;
		
		for (int i = w.length()-1 ; i>=0 ; i-- )
		{
			rev = rev + w.charAt(i);		
		}

		result = result + rev + " " ;
	}

	System.out.println(result);
}
}