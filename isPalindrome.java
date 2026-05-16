import java.util.*;

public class isPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String str = sc.nextLine().trim();
        boolean isPalindrome = false;

        String strRev = "";
        for(int i=str.length();i>0;i--) {
            strRev+=str.charAt(i-1);
        }

        if(str.equals(strRev)) {
            isPalindrome = true;
        } 
        System.out.println(isPalindrome);
    }
}