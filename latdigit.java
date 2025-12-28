package karthika12;

public class latdigit {
	public static void main(String[] args)
	{
		int n=12345;
		if(n>0)		
			System.out.println("The Last Digit is:"+ n%10);
		else
			System.out.println("The Lat Digit is:" + (-n)%10);
	}

}
