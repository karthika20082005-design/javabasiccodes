package karthika12;

public class prime {
	public static void main(String[] args) {
    	int i,n=2,f=1;
        if (n <= 1)
            System.out.println("It is not a prime number");

        for (i = 2; i <= n/2; i++) {
            if (n % i == 0)
            	f=0;
        }
        if(f==1)
        	System.out.println("It is a prime number");
        else
        	System.out.println("It is not a prime number");      
    }
}
