import java.util.Scanner;
class Program1{

	public static void printPattern(int n){
		for(int i=1;i<n;i++){
			for(int j=1;j<=n;j++){
				System.out.print("* ");
			}
			System.out.println();
		}
		
	}
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number is:");
		int n=sc.nextInt();
		printPattern(n);
	}
	
}