import java.util.Scanner;
class Pratice031{
	public static void main(String args[]){
		int arr[][]={{10,20,30,40},{40,50,60,70},{80,90,100,110}};
		int i,j;
		for(i=0;i<arr.length;i++)
		{
			for (j=0;j<arr[i].length;j++)
			{
				System.out.print(arr[i][j]+"\t");

			}
			System.out.println();
		}
	}
}