public class InsertionSort {
    public static void  insertionSort(int[]a){
        for(int i=1;i<a.length;i++){
            int key=a[i];
            int j=i-1;
            while(j>=0&& a[j]>key){
                a[j+1]=a[j];
                j--;
            }
            a[j+1]=key;
        }
    }
     public static void main(String[] args){
		int[] a={12, 8, 15, 18, 10, 16, 11};
		System.out.println("====Before Sorting====");
		for(int x:a)
			System.out.print(x+" ");
		insertionSort(a);	
		System.out.println("\n====After Sorting====");
		for(int x:a)
			System.out.print(x+" ");	
	}
}
