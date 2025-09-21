// Count the number of digit for a given number n
// Logic: jo bhi number milega usko 10 se divide krte rho to ek ek number khatm hote jaayega aur tb tk kro jb tk n>0 rhega aur phir count the number of division
import java.util.Scanner;
public class countdigit {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter number: ");
        int n = in.nextInt();
        int numofdigit = 0;
        int original = n;

        while(n>0){
            n = n/10;
            numofdigit++;
        }

        System.out.println("Number of digit in " +n + "  original" +numofdigit);


        
    }
    
}
