public class table {
    public static void main(String[] args) {
        // for(int i=17; i<=170; i++){
        for(int i=17; i<=170; i=i+17){
            if(i%17==0){
                System.out.println(i);
            }
        }
    }
    
}

// yaha 154 iteration hai loop ke aur usme se sirf 10 print honge to isko optimization krna hoga
// yaha i++ likhe h waha pe i=i+17 kr do