package stack1;

public class Implementation_Of_Stack_Using_Linked_List {
    private static class Node{
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }
    private static class Stack{
        private Node head = null;
        private int size = 0;

        void push(int val){
            Node temp = new Node(val);
            temp.next = head;
            head = temp;
            size++;
        }
        int peek() throws Error{
            if(head == null){
                throw new Error("Stack is Empty");
            }
            return head.val;
        }
        int pop() throws Error{
            if(head == null){
                throw new Error("Stack is Empty");
            }
            Node temp = head;
            head = head.next;
            size--;
            return temp.val;
        }
        void displayrev(){
            Node temp = head;
            while(temp != null){
                System.out.print(temp.val + " ");
                temp = temp.next;
            }
            System.out.println();

        }
        void displayrec(Node h){
            if (h == null) return;
            displayrec(h.next);
            System.out.print(h.val + " ");
        }
        void display(){
            displayrec(head);
            System.out.println();
        }
        int size(){
            return size;
        }
        boolean isEmpty(){
            if(size == 0) return true;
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
        System.out.println(st.peek());
        st.pop();
        st.display();
    }
}
