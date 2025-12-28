package karthika12;

public class countthedigits {
	public static void main(String[] args)
	{
		int count=0;
		int n=1234567;
		while(n>0)
		{
			n = n/10;
			count++;
		}
		System.out.println(count);
	}
}
