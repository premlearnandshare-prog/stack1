package stack1;

public class implementation_of_stack_Using_Array {
    private static class Stack {
        private int[]arr = new int[10];
        private int idx = 0;

        void push(int x) throws Error{
            if(isFull()){
                throw new Error("Stack is Empty");
            }
            arr[idx] = x;
            idx++;
        }
        void display(){
            for (int i = 0; i <= idx - 1; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
        int peek() throws Error{
            if(idx == 0){
                throw new Error("Stack is Empty");
            }
            return arr[idx - 1];
        }
        int pop(){
            int top = idx - 1;
            arr[idx - 1] = 0;
            idx--;
            return top;
        }
        int size(){
            return idx;
        }
        boolean isEmpty(){
            if(idx == 0) return true;
            else return false;
        }
        boolean isFull(){
            if(idx == arr.length) return true;
            else return false;
        }
        int capecity(){
            return arr.length;
        }

    }
    public static void main(String[] args){
         Stack st = new Stack();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.display();
        System.out.println(st.peek());
        st.pop();
        st.display();
        System.out.println(st.size());
        System.out.println(st.isEmpty());
        System.out.println(st.isFull());
        System.out.println(st.capecity());


    }
}
