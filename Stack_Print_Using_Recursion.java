package stack1;
import java.util.Stack;
public class Stack_Print_Using_Recursion {
    public static void display(Stack<Integer> st){
        if (st.size() == 0) return;
        int top = st.pop();
        display(st);
        st.push(top);
        System.out.print(st.peek() + " ");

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
