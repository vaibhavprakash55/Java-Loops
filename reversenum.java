// PRint reverse number

import java.util.Scanner;
public class reversenum {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        for(int num = n; num>=1; num--){
            System.out.println(num);
        }
    }
    
}
