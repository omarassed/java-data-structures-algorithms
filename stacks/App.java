package stacks;

public class App {
    public static void main(String[] args) {
        Stack myStack = new Stack(20);

        myStack.printStack();
        myStack.getTop();
        myStack.getHeight();
        myStack.push(15);
        System.out.println();
        myStack.printStack();
        System.out.println();
        myStack.pop();
        myStack.printStack();
    }
}
