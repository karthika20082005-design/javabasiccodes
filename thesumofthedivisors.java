package karthika12;

public class thesumofthedivisors {
	public static void main(String[] args)
	{
		
		int n=7,i,sum=0;
		for(i=1;i<n;i++)
		{
			sum+=n/i;
		}
		System.out.println(sum);
	}
}
