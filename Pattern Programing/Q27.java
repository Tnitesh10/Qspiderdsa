import java.util.*;
class Q27{
	public static void printPattern(int n){
		int star=1; char c='A';
		for(int i=1;i<=n;i++){
			for(int j=1;j<=star;j++){
				System.out.print(c++ +"\t");
			}
			star++;
			System.out.println();
		}
	}
	
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of rows : ");
		int n=sc.nextInt();
		printPattern(n);
	}
}