import java.util.Scanner;
class Array13
{
    public static void main (String args[]){
        int arr[];   //array declartion
        arr=new int[4 ]; //array instantion
        arr[0]=10; //array initlization
        arr[1]=20;
        arr[2]=30;
        arr[3]=40;
        int index;
        for(index=0;index<arr.length;index++)
        {
	        System.out.print(arr[index]+" ");
	    }
	}
}
