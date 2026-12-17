package Week7;

import java.io.*;
import java.util.*;

public class palindromeCheck {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String A = sc.next();
        int n = A.length();
        boolean isPalindrome = true;
        for (int i = 0; i < n; i++){
            if (A.charAt(i) != A.charAt(n - i - 1)) {
                isPalindrome = false;
                System.out.println("No");
                break;
            }
        }
        if (isPalindrome){
            System.out.println("Yes");
        }

    }
}
