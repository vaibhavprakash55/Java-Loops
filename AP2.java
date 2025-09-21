// Display this AP- 2,5,8,11.... upto n terms
// let kisi ko AP ka formula nhii aata uske liye

import java.util.Scanner;
public class AP2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = in.nextInt();

        int a = 2, d= 3;
        for(int i=1;i<=n; i++){
            System.out.print(a + " ");
            a = a+d;
        }

        
    }
    
}

// iss ques me hmlog AP ke ques ko first term dekhe then common diffrence phir condition
