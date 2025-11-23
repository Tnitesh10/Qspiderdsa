import java.util.Scanner;

public class Q7 {
    public static int getSumOfEvenCubesNaturalNumbers(int n){
        int sum=0;
        int i=1;
        while(i<=n){
            if(i%2==0)
            sum=sum+i*i*i;
            i++;
        }
        return sum;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the range : ");
        int n=sc.nextInt();
        int sum=getSumOfEvenCubesNaturalNumbers(n);
        System.out.println("sum of odd natural numbers is: "+ sum);
    }
    
}


