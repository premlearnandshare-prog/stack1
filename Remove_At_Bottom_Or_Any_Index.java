package stack1;
import java.util.Stack;

public class Remove_At_Bottom_Or_Any_Index {
    public static void Remove_At_Any_Index(Stack<Integer> st1, int idx){
        Stack<Integer> st2 = new Stack<>();
        while (st1.size() > idx){
            st2.push(st1.pop());
        }
        st1.pop();
        while (st2.size() > 0){
            st1.push(st2.pop());
        }
    }
    public static void Remove_At_Bottom(Stack<Integer> st1){
        Stack<Integer> st2 = new Stack<>();
        while (st1.size() > 0){
            st2.push(st1.pop());
        }
        st2.pop();
        while (st2.size() > 0){
            st1.push(st2.pop());
        }
    }
    public static void main(String[] args){
        Stack<Integer> st1 = new Stack<>();
        st1.push(10);
        st1.push(20);
        st1.push(30);
        st1.push(40);
        System.out.println(st1);
        // Remove_At_Bottom(st1);
        // Remove_At_Any_Index(st1,2);
        System.out.println(st1);
    }
}
