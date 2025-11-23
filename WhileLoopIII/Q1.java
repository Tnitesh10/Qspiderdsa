public class Q1 {

    public static void printDigitFromRighttoLeft(int n){
        while(n>0){
            int rem=n%10;
            System.out.println(rem);
            n/=10;
        }
    }
    public static  void main(String[]args){
        int n=43705;
        printDigitFromRighttoLeft(n);

    }
}
