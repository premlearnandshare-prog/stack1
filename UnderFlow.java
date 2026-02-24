package stack1;

import java.util.Stack;

public class UnderFlow {
    public static void main(String[] args){
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        System.out.println(st); // 10 20 30 40
        st.pop();
        System.out.println(st); // 10 20 30
        st.pop();
        System.out.println(st); // 10 20
        st.pop();
        System.out.println(st); // 10
        st.pop();
        System.out.println(st); // []
        // st.pop(); // --> Error
        // System.out.println(st); // ERROR
    }
}
