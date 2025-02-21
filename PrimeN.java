import java.util.Scanner;

public class PrimeN {
    public static void main(int n) {
        Scanner abhi = new Scanner(System.in);
        System.out.print("Enter the value of N: ");
        int n = abhi.nextInt();
        abhi.close();
        int count = 0, num = 2;
        
        while (count < n) {
            if (isPrime(num)) {
                System.out.print(num + " ");
                count++;
            }
            num++;
        }
    }
    private static boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}

