package karthika12;

public class amstrong {
	public static void main(String[] args)
	{
		int n = 351;
		int m;
		m = n;
		int ams=0,rem;
		while(n>0)
		{
			rem = n%10;
			ams = ams + rem*rem*rem;
			n = n/10;
			
		}
		if(ams==m)
			System.out.println("It is an Amstrong Number");
		else
			System.out.println("It is not an Amstrong Number");
	}
}
