// Display this AP- 2,5,8,11.... upto n terms
import java.util.Scanner;

public class AP1 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = in.nextInt();
        // int a = in.nextInt();
        // int d = in.nextInt();

        // int An = a+(n-1)*d;  
        for(int i = 2; i<=(3*n)-1;i+=3){
            System.out.print(i + " ");
        }
    }
}

// iss ques me for loop me initialisation to pta tha autr increment bhii bss Condition pata krna tha
// condition: condition hmko AP ke nth term wale formula se milega 
// i<=n nhii krna h Q ki let suppose 10 term chahiye to i<=n ka mtlb ho gya 10 tk print krega , 10 terms print nhii krega

