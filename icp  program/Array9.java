import java.util.Scanner;
class Array8{
	public static void main(String args[]){

		int arr[][]={{10,20,30},{40,50,60}};
		
		int i,j;
		for(i=0;i<2;i++){

			for (j=0;j<3;j++){

				System.out.print(arr[i][j]+"\t");
			}
			System.out.println();
		}

	}
}