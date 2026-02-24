package stack1;

public class Implementation_Using_LinkedList {
    private static class Node{
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }
    private static class Stack {
        Node head = null;
        int size = 0;

        void display_reverse(){
            Node temp = head;
            while(temp != null){
                System.out.print(temp.val + " ");
                temp = temp.next;
            }
            System.out.println();
        }
        void print(Node temp){
            if (temp == null){
                return;
            }
            print(temp.next);
            System.out.print(temp.val + " ");
        }
        void display(){
            print(head);
            System.out.println();
        }
        void push(int val){
            Node temp = new Node(val);
            temp.next = head;
            head = temp;
        }
        int pop(){
            Node temp = head;
            head = head.next;
            return temp.val;
        }
        int peek(){
            return head.val;
        }
        boolean isEmpty(){
            if(head == null) return true;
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
    }
}
