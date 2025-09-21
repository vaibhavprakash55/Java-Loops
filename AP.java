
// nth term = a+(n-1)d  a= first term , n= no of terms, d = common diiference
// Sn = n/2[2a+(n-1)d]
import java.util.Scanner;
public class AP {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter number of terms: ");
        int n = in.nextInt();
        System.out.println("Enter first term: ");
        int a = in.nextInt();
        System.out.println("Enter common diffrence: ");
        int d = in.nextInt();

        int nth = a+(n-1)*d;

        System.out.println(nth);
    }
}
