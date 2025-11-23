import java.util.Scanner;
public class Q3 {
    public static int getSumOfOddNaturalNumbers(int n){
        int sum=0;
        int i=1;
        while(i<=n){
            if(i%2==1)
            sum=sum+i;
            i++;
        }
        return sum;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the range: ");
        int n=sc.nextInt();
        int sum=getSumOfOddNaturalNumbers(n);
        System.out.println("sum of odd natural number is : " + sum);
    }
}
