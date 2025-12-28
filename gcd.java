package karthika12;

public class gcd {
	 public static void main(String[] args)
	 {
		 int divi,div,rem=1;
		 int x=7,y=10;
		 if (x>y)
		 {
			 divi = x;
			 div = y;
		 }
		 else
		 {
			 divi = y;
			 div = x; 
		 }
		 while(rem!=0)
		 {
			 rem = divi%div;
			 if(rem!=0)
			 {
				 divi = div;
				 div = rem;
			 }
		 }
		 System.out.println(div);
	 }
}
