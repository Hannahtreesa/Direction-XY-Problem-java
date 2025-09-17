import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();          
        char c = sc.next().charAt(0);  
        
        int x = 0, y = 0;              
        
        if (c == 'T') {
            y = 0 + n;   
        } else if (c == 'B') {
            y = 0 - n;   
        } else {
            System.out.print("Invalid input");
               
        }
        
        System.out.printf("(%d,%d)", x, y);
    }
}
