package stack1;

import java.util.Stack;

public class stack_print_iterative_Method {
    public static void display(Stack<Integer> st){
        Stack<Integer> st2 = new Stack<>();
        while(st.size() > 0){
            st2.push(st.pop());
        }

        while(st2.size() > 0){
            System.out.print(st2.peek() + " ");
            st.push(st2.pop());
        }

        System.out.println();
    }
    public static void main(String[] args){
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);

        display(st);
    }
}
