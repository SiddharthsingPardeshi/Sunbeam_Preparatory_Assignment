//Accept n numbers through command-line arguments and find and display the maximum number.

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class MaxNumber {
     
    public static int maxNum(int arr[]){
          int max = Integer.MIN_VALUE;
            for(int i=0;i<arr.length;i++){
              if(arr[i]>max){
                max = arr[i];
                
              }
            }
        return max;
            
    }


    public static void main(String[]args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter the number ");
        int size = Integer.parseInt(br.readLine());
        int arr[]=new int[size];
        for(int i=0;i<arr.length;i++){
             arr[i] = Integer.parseInt(br.readLine());
        }
        int ans = maxNum(arr);
        System.out.println("Maximum number is:"+ ans);

    }
}