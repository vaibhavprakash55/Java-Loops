// Display this GP - 1,2,4,8... upto n
import java.util.Scanner;
public class GP1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number of terms: ");
        int n = in.nextInt();

        int a = 1 ,r=2;

        for(int i = 1; i<=n; i++){
            System.out.print(a + " ");
            a *= r;  // ye condition
        }

    }
    
}
