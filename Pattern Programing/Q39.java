import java.util.*;
class Q39{
	public static void printPattern(int n){
		int space=n-1;  int star=1; int num=n; 
		for(int i=1;i<=n;i++){
			for(int j=1;j<=space;j++){
				System.out.print("  ");
			}
		     			for(int j=1;j<=star;j++){
						System.out.print(num +"  ");
							
						
					}
			
			   space--; star++; num--;
			System.out.println();
		}
	}

	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of rows:");
		int n=sc.nextInt();
		printPattern(n);
	}

}
		           