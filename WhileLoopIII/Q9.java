public class Q9 {
    public static int getCount(int n){
        int count=0;
        while(n>0){
            int rem=n%10;
            if(rem==3)
            count++;
            n/=10;
        }
        return count;
    }
    public static void main(String[]args){
        int n=4373533;
        int count=getCount(n);
        System.out.println("number of "+n+"is:"+count);
    }
}
