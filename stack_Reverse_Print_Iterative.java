package stack1;

import java.util.Stack;

public class stack_Reverse_Print_Iterative {
    public static void display_reverse(Stack<Integer> st1){
        Stack<Integer> st2 = new Stack<>();
        // st1 --> st2
        while(st1.size() > 0){
            st2.push(st1.pop());
        }

        Stack<Integer> st3 = new Stack<>();
        // st2 --> st3
        while(st2.size() > 0){
            st3.push(st2.pop());
        }

        // st3 --> st1
        while(st3.size() > 0){
//            System.out.print(st3.peek() + " ");
            st1.push(st3.pop());
            System.out.print(st1.peek() + " ");
        }
    }
    public static void main(String[] args){
     Stack<Integer> st1 = new Stack<>();
        st1.push(10);
        st1.push(20);
        st1.push(30);
        st1.push(40);

        display_reverse(st1);
    }
}
