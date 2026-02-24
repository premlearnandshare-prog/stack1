package stack1;

import java.util.Stack;

public class Stack_Reverse_Print_Using_Recursion {
    public static void pushAtBottom(Stack<Integer> st, int top){
        if(st.size() == 0){
            st.push(top);
            System.out.println(st.peek());
            return;
        }

    }
    public static void display_reverse(Stack<Integer> st){
        if (st.size() == 0) return;
        int top = st.pop();
        display_reverse(st);
        pushAtBottom(st,top);
    }
    public static void main(String[] args){
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);

        display_reverse(st);
    }
}
