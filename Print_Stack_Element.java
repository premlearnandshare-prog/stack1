package stack1;
import java.util.Stack;
public class Print_Stack_Element {
    public static void disply_Reverse_recursion(Stack<Integer> st1){
        if (st1.size() == 0) return;
        System.out.print(st1.peek() + " ");
        int top = st1.pop();
        disply_Reverse_recursion(st1);
        st1.push(top);
        System.out.println();
    }
    public static void disply_recursion(Stack<Integer> st1){
        if (st1.size() == 0) return;
        int top = st1.pop();
        disply_recursion(st1);
        st1.push(top);
        System.out.print(st1.peek() + " ");
    }
    public static void display_Using_Extra_Stack(Stack<Integer> st1){
        Stack<Integer> st2 = new Stack<>();
        while (st1.size() > 0) {
            st2.push(st1.pop());
        }
        while(st2.size() > 0){
            System.out.print(st2.peek() + " ");
            st1.push(st2.pop());
        }
        System.out.println();
    }
    public static void display_Using_Extra_Array(Stack<Integer> st1){
         int n = st1.size();
         int[]arr = new int[n];
         int i = n - 1;
         while (st1.size() > 0) {
             arr[i] = st1.pop();
             i--;
         }
         for (int j = 0; j <= n - 1; j++) {
             st1.push(arr[j]);
             System.out.print(st1.peek() + " ");
         }
        System.out.println();
    }
    public static void main(String[] args){
        Stack<Integer> st1 = new Stack<>();
        st1.push(10);
        st1.push(20);
        st1.push(30);
        st1.push(40);
        // display_Using_Extra_Stack(st1);
        // display_Using_Extra_Array(st1);
        // disply_recursion(st1);
        // disply_Reverse_recursion(st1);
        System.out.println();
        System.out.println(st1);
    }
}
