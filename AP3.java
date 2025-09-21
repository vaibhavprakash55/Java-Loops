// Print this series- 99,95,91,87,... upto all terms which are positive

import java.util.Scanner;
public class AP3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        int a = 99 , d = 4;
        for(int i= n; i>=1;i=i--){
            System.out.print(a+" ");
            a = a-d;
        }
    }
    
}
