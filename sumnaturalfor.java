// Using for loop print sum of all natural number

import java.util.Scanner;
public class sumnaturalfor {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = in.nextInt();
        int sum = 0;
        for(int num = 1; num<=n; num++){
            sum = sum+num;
        }
        System.out.println(sum);
        
    }
    
}
