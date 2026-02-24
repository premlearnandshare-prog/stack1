package stack1;

import java.util.Stack;

public class insert_At_Bottom_Or_Any_Index {
    public static void pushAtAnyIndex(Stack<Integer> st1,int idx,int val){
         Stack<Integer> st2 = new Stack<>();
         while(st1.size() >= idx){
             st2.push(st1.pop());
         }
         st1.push(val);
         while (st2.size() > 0){
             st1.push(st2.pop());
         }
    }
    public static void push_At_Bottom(Stack<Integer> st1){
        Stack<Integer> st2 = new Stack<>();
        while(st1.size() > 0){
            st2.push(st1.pop());
        }
        st1.push(100);
        while(st2.size() > 0){
            st1.push(st2.pop());
        }
    }
    public static void push_At_Bottom_Recursion(Stack<Integer> st1,int val){
        if (st1.size() == 0){
            st1.push(val);
            return;
        }
        int top = st1.pop();
        push_At_Bottom_Recursion(st1,val);
        st1.push(top);
    }
    public static void main(String[] args){
        Stack<Integer> st1 = new Stack<>();
        st1.push(10);
        st1.push(20);
        st1.push(30);
        st1.push(40);
        System.out.println(st1);
        // push_At_Bottom(st1);
        // pushAtAnyIndex(st1,2,100);
        push_At_Bottom_Recursion(st1,22);
        System.out.println(st1);
    }
}
