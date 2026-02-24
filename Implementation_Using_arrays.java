package stack1;

public class Implementation_Using_arrays {
    private static class Stack {
        int[]arr = new int[10];
        int idx = 0;
        void push(int val) throws Error{
            if (isFull()){
                throw new Error("Stack OverFlow Error");
            }
            arr[idx] = val;
            idx++;
        }
        int peek(){
            return arr[idx];
        }
        int pop(){
            int top = arr[idx - 1];
            idx--;
            arr[idx] = 0;
            return top;
        }
        void display(){
            for (int i = 0; i < idx; i++) {
                System.out.print(arr[idx] + " ");
            }
            System.out.println();
        }
        boolean isEmpty(){
            if (idx == 0) return true;
            else return false;
        }
        boolean isFull(){
            if (idx == arr.length) return true;
            else return false;
        }
    }
    public static void main(String[] args){
     Stack st = new Stack();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.display();
        st.pop();
        System.out.println(st.peek());
        st.display();
    }
}
