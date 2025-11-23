public class SelectionSort {
    public static void selectionSort(int[]a){
        for (int i=0;i<a.length-1;i++){
            int min=a[i];
            int index=i;
            for(int j=i+1;j<a.length;j++){
                if(a[j]<min){
                    min=a[j];
                    index=j;
                }
            }
            a[index]=a[i];
            a[i]=min;
        }
    }

    public static void main(String[] args) {
        int a[]={10,25,56,45,4,36,9};
        selectionSort(a);
        for(int x: a)
            System.out.println(x);
        System.out.println(a);
    }
}
