import java.util.Scanner;
public class Q8 {
    public static int getCount(int n){
        int count=0;
        while(n>0){
            int rem=n%10;
            if(rem==0)
            count++;
            n/=10;
        }
        return count;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number :");
        int n=sc.nextInt();
        int count=getCount(n);
        // int n=430705;
        // int count=getCount(n);
        System.out.println("number"+n+"is:"+count);
    }
}
