public class CountSort {
    public static void countSort(int []a){
        int min=a[0];int max=a[0];
        for(int x:a){
            if(x>max)
            max=x;
            else if(x<min)
            min=x;
        }

        int[]freq=new int[max-min+1];
        for(int x:a)
        freq[x-min]++;
        int i=0;
        for(int j=0;j<freq.length;j++){
            while(freq[j]>0){
                a[i++]=j+min;
                freq[j]--;
            }
        }

    }
     public static void main(String[] args){
        int[] a={12,8,15,18,10,16,11};
        System.out.println("====Before Sorting====");
        for(int x:a)
        System.out.print(x+" ");
        countSort(a);
        System.out.println("\n====After Sorting");
        for(int x:a)
        System.out.print(x+" ");
    }
}
