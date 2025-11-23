import java.util.Scanner;

public class Q4 {
    
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter the range: ");
        int n=sc.nextInt();
       
        int sum=getSumOfSquaresNaturalNumbers(n);
        System.out.println( "sum is: "+sum);
    }

    public static int getSumOfSquaresNaturalNumbers(int n){
        int sum=0;
        int i=1;
        while(i<=n){
            sum=sum+i*i;
            i++;
        }
        return sum;
    }
}


