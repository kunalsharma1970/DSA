import java.util.*;
public class Practice{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n<=1){
            System.out.println("no");
        }else{
            boolean prime=true;
            for(int i=2;i<n;i++){
                if(n%i==0){
                    prime=false;
                    break;
                }
            }
            System.out.println(prime?"yes":"no");
        }
        sc.close(); 
     }
}