import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class StringPalindrome{

     public static void stringPal(String str){
        int i=0,j=str.length()-1;
        while(i<j){
            if(str.charAt(i)!=str.charAt(j)){
                System.out.println("Not Palindrome");
                return;
            }
            i++;
            j--;

        }
        System.out.println("Palindrone");
        
     }

    public static void main(String[]args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter a String ");
        String str =br.readLine();
        stringPal(str);
     
    }
}