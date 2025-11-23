import java.util.Scanner;
public class Q13 {
    public static double getSumofSeries(int n){
        int sum=0;
        int i=1;
        while(i<=n){
        sum=sum+1.0/i;
        i++;
        }
        return sum;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the range");
        int n=sc.nextInt();
        double sum=getSumofSeries(n);
        System.out.println("sum of series is : "+ sum);
    }
}
