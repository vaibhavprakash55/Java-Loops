// Print Sum of first n natural numbers, where n is the input.

import java.util.Scanner;
public class sumnatural {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number upto where you have to sum: ");
        int n = in.nextInt();
        int num = 1; // iss num ko uper likho ya neeche no effect
        int sum = 0;
        
        while(num<=n){
            sum = sum+num;
            num=num+1;
        }

        System.out.println(sum);
    }
    
}


// initialize
//while(condn){
//    final expresiion ya code}