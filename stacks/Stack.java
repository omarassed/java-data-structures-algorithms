package stacks;

public class Stack {

    /*
    Can represent a stack with a linked list, with the beginning of the linkedlist being the "top" of the stack.
    Adding/removing items from the beginning of the linkedlist are both O(1) operations, while only adding to end
    of a linked list is O(1). So there is no need to have a corresponding variable for "tail" in a stack.
    */


    private Node top;
    private int height;

    public Stack(int value) {
        Node newNode = new Node(value);
        top = newNode;
        height = 1;
    }

    class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    public void printStack() {
        Node temp = top;
        while (temp != null) {
            System.out.println(temp.value);
            temp = temp.next;
        }
    }

    public void getTop() {
        System.out.println("Top: " + top.value);
    }

    public void getHeight() {
        System.out.println("Height: " + height);
    }

// Challenge: Create a method for pushing/popping values onto/off of a stack

    public void push(int value) {
        /*
        1. Create a new node whose value is the input parameter
        2. If the stack empty, top == null, so newNode.next = top covers height == 0 edge case
        3. Push newNode to be the top
        4. Increment the height.
         */
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
        height++;
    }

    public Node pop() {
        /*
        1. Check for edge case height == 0
        2. Create variable for current value of top
        3. If height >= 1 or more, to pop the current top value off the stack we need the new top to be whatever top.next is.
        4. Decrement height.
        5. Clean up temp.next by setting equal to null, return the popped temp.
         */

        if (height == 0) return null;
        Node temp = top;
        top = top.next;
        temp.next = null;
        height--;
        return temp;
    }
}
