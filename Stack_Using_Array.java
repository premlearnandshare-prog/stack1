package stack1;

public class Stack_Using_Array {
    private static class Stack {
        private int[] arr= new int[10];
        private int idx = 0;

        void display(){
            for (int i = 0; i <= idx - 1; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
        int size(){
            return arr[idx-1];
        }
        void push(int val) throws Error{
            if(isFull()){
                throw new Error("Stack is Full");
            }
            arr[idx] = val;
            idx++;
        }
        int peek(){
            return arr[idx - 1];
        }
        int pop(){
             int top = arr[idx - 1];
             idx--;
            arr[idx] = 0;
             return top;
        }
        boolean isFull(){
            if (idx == arr.length) return true;
            else return false;
        }
        boolean isEmpty(){
            if (idx == 0) return true;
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
        st.display();
        System.out.println(st.peek());
        System.out.println(st.isEmpty());
        System.out.println(st.isFull());
    }
}
