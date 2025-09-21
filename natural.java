// Print n natural number

import java.util.Scanner;
public class natural {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter number: ");
        int n = in.nextInt();
        int num = 1;  // kaha se start krna wo initialize kr do
        while(num<=n){   // condition lagana h
            System.out.println(num);
            num = num+1;  // iteration: mtlb increase krna ya decrease
        }
    }
    
}
