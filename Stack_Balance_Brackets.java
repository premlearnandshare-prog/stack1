package stack1;

import java.util.*;

public class Stack_Balance_Brackets {
    public static boolean isBalanced(String str){
        Stack<Character> stack = new Stack<Character>();
        int n = str.length();
        for (int i = 0; i < n; i++) {
            char ch = str.charAt(i);
            if(ch == '('){
                stack.push(ch);
            }
            else {
                if (stack.size() == 0) return false;
                if (stack.peek() == '('){
                    stack.pop();
                }
            }
        }
        if (stack.size() == 0) return true;
        else return false;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        System.out.println(isBalanced(str));
    }
}
