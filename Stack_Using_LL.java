package stack1;

public class Stack_Using_LL {
    private static class Node {
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }
    private static class Stack{
        Node head = null;
        int size = 0;
        void push(int x){
            Node temp = new Node(x);
            temp.next = head;
            head = temp;
            size++;
        }
        int peek(){
            return head.val;
        }
        int pop() throws Error{
            if (head == null) {
                throw new Error("Stack is Empty");
            }
            int top = head.val;
            head = head.next;
            size--;
            return top;
        }
        void display_reverse(){
            Node temp = head;
            while(temp != null){
                System.out.print(temp.val + " ");
                temp = temp.next;
            }
            System.out.println();
        }
        void display2(Node temp){
            if(temp == null) return;
            display2(temp.next);
            System.out.print(temp.val + " ");
        }
        void display(){
            display2(head);
            System.out.println();
        }
        int size(){
            return size;
        }
    }
    public static void main(String[] args){
     Stack st = new Stack();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.display_reverse();
        st.display();
        System.out.println(st.peek());
        System.out.println(st.pop());
        st.display();
        System.out.println(st.size());
    }
}
