public class Q7 {
    public static int getCount(int n){
        int count=0;
        while(n>0){
            count++;
            n/=10;
        }
        return count;
    }

    public static void main(String[]args){
        int n=42375;
        int count=getCount(n);
        System.out.println("total Digit "+n+"is:"+count);
    }
}
