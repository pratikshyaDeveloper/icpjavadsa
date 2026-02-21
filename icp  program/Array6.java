import java.util.Scanner;
class Array6 {
    public static void main(String[] args) {
        int arr[] = {5, 7, 8, 23, 45};

        int temp = arr[0];                  
        arr[0] = arr[arr.length - 1];       
        arr[arr.length - 1] = temp;    
        for (int i = 0; i < arr.length; i++)
         {
            System.out.print(arr[i] + " ");
        }
    }
}