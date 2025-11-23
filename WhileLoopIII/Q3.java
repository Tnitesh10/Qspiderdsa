public class Q3 {
    public static void printEachOddDigit(int n){
        while(n>0){
            int rem=n%10;
            if(n%2==1)
            System.out.println(rem);

            n/=10;
        }
    }

    public static void main(String[] args) {
        int n=43705;
        printEachOddDigit(n);
    }
}
