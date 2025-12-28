package karthika12;

import java.util.Scanner;

public class palindrome {
	public static void main(String[] args)
	{
		int f = 1;
		Scanner s = new Scanner(System.in);
		System.out.print("Enter the number : ");
		String n = s.next();
		char a[] =new char[10];
		a = n.toCharArray();
		int i =0;
		int j = a.length-1;
		while(j>i)
		{
			if(a[i]!=a[j])
			{
				f=0;
			}
			i++;
			j--;
		}
		if(f==1)
			System.out.println("It is a Palindrome");
		else
			System.out.println("It is not a Palindrome");	
		
	}
}
