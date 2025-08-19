
class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class stackusinglinkedlist {
    private Node top;
    public stackusinglinkedlist() {
        top = null; 
    }
    public void push(int value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
        System.out.println("Pushed " + value);
    }
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow! Cannot pop");
            return -1; // Or throw exception
        }
        int value = top.data;
        top = top.next;
        return value;
    }
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;  // Or throw exception
        }
        return top.data;
    }
    public boolean isEmpty() {
        return top == null;
    }
    public static void main(String[] args) {
        stackusinglinkedlist stack = new stackusinglinkedlist();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element is " + stack.peek());

        System.out.println("Popped element is " + stack.pop());
        System.out.println("Popped element is " + stack.pop());

        System.out.println("Stack empty? " + stack.isEmpty());

        System.out.println("Popped element is " + stack.pop());

        System.out.println("Popped element is " + stack.pop());  
    }
}
