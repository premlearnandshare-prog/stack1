package stack1;

import java.util.Stack;

public class Reverse_Array {
    public static void print(char[]arr){
         for(char ele : arr){
             System.out.print(ele + " ");
         }
        System.out.println();
    }
    public static void main(String[] args){
        char[]arr = {'h','e','l','l','o'};
        print(arr);
        reverse_Array(arr);
        print(arr);

    }


    public static void reverse_Array(char[]arr){
        Stack<Character> stack = new Stack<>();
        int n = arr.length;
        for (int i = 0; i <= n - 1; i++) {
            stack.push(arr[i]);
        }
        int i = 0;
        while(stack.size() > 0){
            arr[i] = stack.pop();
            i++;
        }

    }
}
