import java.util.*;
class Q17{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the numbers in rows : ");
		int n=sc.nextInt();
		printPattern(n);

	}
	
	public static void printPattern(int n){
		int num=1;
		for(int i=1;i<=n;i++){
			for(int j=1;j<=num;j++)
				System.out.print(i+" ");
			
			num++;
	
			System.out.println();
		}
	}
	
}