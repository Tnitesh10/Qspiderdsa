public class Q2 {
    public static void printEachEvenDigit(int n){
        while(n>0){
            int rem=n%10;
            if(rem%2==0)
            System.out.println(rem);
            n/=10;
        }
    }

    public static void main(String[]args){
        int n=43705;
        printEachEvenDigit(n);
    }
}
