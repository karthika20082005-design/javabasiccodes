package karthika12;

public class perfect {
	public static void main(String[] args)
	{
		
		int n=6,i,sum=0;
		for(i=1;i<Math.sqrt(n);i++)
		{
			if(n%i==0) {
				sum+=i;
				if(n/i!=n)
					sum+=n/i;
		}
		}
		if(sum==n)
			System.out.println("It is a Perfect number");
		else
			System.out.println("It is a Perfect number");
	}
	}
