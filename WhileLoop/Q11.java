import java.util.Scanner;
public class Q11 {
    public static int getSumofSeries(int n){
        int sum=0;
        int i=1;
        while(i<=n){
        sum=sum+i*(i+1)*(i+1);
        i++;
        }
        return sum;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the range");
        int n=sc.nextInt();
        int sum=getSumofSeries(n);
        System.out.println("sum of series is : "+ sum);
    }
    

}
