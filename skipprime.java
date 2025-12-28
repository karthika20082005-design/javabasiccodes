package karthika12;
public class skipprime { 
    static int prime(int n) {
    	int i;
        if (n <= 1)
            return -1;

        for (i = 2; i <= n/2; i++) {
            if (n % i == 0)
                return -1;
        }
        return n;
    }

    public static void main(String[] args) {

        int n = 7,i;
        int result = 1;

        for (i = 1; i <= n; i++) {
            if (prime(i)!=i) {
                result *= i;
                continue;
            }
            System.out.println(i + " "); 
        }

        System.out.println("Result: " + result);
    }
}
