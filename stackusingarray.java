// StackUsingArray.java
public class StackUsingArray {
 private static final int MAX = 3;
 private int[] stack;
 private int top;

 // Constructor to initialize the stack
 public StackUsingArray() {
 stack = new int[MAX];
 top = -1;
 }

 // Method to push an element onto the stack
 public void push(int value) {
 if (top == MAX - 1) {
 System.out.println("Stack is full (Overflow).");
 } else {
 stack[++top] = value;
 System.out.println(value);
 }
 }

 // Method to pop an element from the stack
 public void pop() {
 if (top == -1) {
 System.out.println("Stack is empty (Underflow).");
 } else {
13
 System.out.println("Popped element: " + stack[top--]);
 }
 }

 // Method to peek at the top element
 public void peek() {
 if (top == -1) {
 System.out.println("Stack is empty.");
 } else {
 System.out.println("Top element: " + stack[top]);
 }
 }

 // Method to check if stack is empty
 public boolean isEmpty() {
 return top == -1;
 }

 // Method to check if stack is full
 public boolean isFull() {
 return top == MAX - 1;
 }

 // Method to display stack elements
 public void display() {
 if (isEmpty()) {
 System.out.println("Stack is empty.");
 } else {
 System.out.print("Stack elements: ");
 for (int i = top; i >= 0; i--) {
 System.out.print(stack[i] + " ");
 }
 System.out.println();
 }
 }

 // Main method to test the stack implementation
 public static void main(String[] args) {
 StackUsingArray stack = new StackUsingArray();

 System.out.println("=== Stack Implementation Using Arrays ===\n");

 // Push elements
 stack.push(10);
14
 stack.push(20);
 stack.push(30);

 // Display stack
 stack.display();

 // Peek at top element
 stack.peek();

 // Pop element
 stack.pop();

 // Display stack after pop
 stack.display();

 // Test overflow condition
 System.out.println("\nTesting overflow condition:");