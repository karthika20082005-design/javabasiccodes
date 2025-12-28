package karthika12;
public class skipprime2 {
	static boolean prime(int n) {
    	int i;
        if (n <= 1)
            return false;

        for (i = 2; i <= n/2; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }
    public static void main(String[] args) {

        int n = 12,i;
        int result = 1;

        for (i = 1; i <= n; i++) {
            if (!prime(i)) 
            {
                result *= i;
                continue;
            }
            System.out.println(i + " "); 
        }

        System.out.println("Result: " + result);
    }
}