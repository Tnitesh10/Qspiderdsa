import java.util.Scanner;
public class Q31 {
    public static boolean hasAlternatingBits(int n){
        int oldBit=n%2;
        n/=2;
        while(n>0){
            int newBit=n%2;
            if(oldBit==newBit)
               return false;
            
            oldBit=newBit;
            n/=2;
        }
        return true;

    }
    public static void main(String[]args){
         Scanner sc= new Scanner(System.in);
         System.out.println("enter the number:");
         int n=sc.nextInt();
         System.out.println("Has alternating bits?"+hasAlternatingBits(n));
    }

         
    }
    


