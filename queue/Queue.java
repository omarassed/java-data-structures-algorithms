package queue;

/*
Similar to stacks, queues can also be represented as a linked list. Queues follow the principle of FIFO,
whereby elements are added to the end of the queue and removed from the front. Done in this way, these operations are
O(1).
 */

public class Queue {
    private Node first;
    private Node last;
    private int length;

    public Queue(int value) {
        Node newNode = new Node(value);
        first = newNode;
        last = newNode;
        length = 1;
    }

    class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    public void printQueue() {
        Node temp = first;
        while (temp != null) {
            System.out.println(temp.value);
            temp = temp.next;
        }
    }

// Challenge: Create method for enqueueing and de-queueing values to/from a queue.

    /*
    1. Create a node who value is the input parameter's value.
    2. Check the edge case where the queue is empty, enqueueing the first element means first and last are both set to it.
    3. Set the current "last" value's next pointer points to the newNode. This makes it the new "last", so...
    4. Update last by setting it equal to newNode.
    5. Increment length.
     */

    public void enqueue(int value) {
     Node newNode = new Node(value);
     if (length == 0) {
        first = newNode;
        last = newNode;
     } else {
        last.next = newNode;
        last = newNode;
     }
     length++;
     }

     /*
     1. For dequeueing, the edge cases we check for are when the queue is empty and when it only contains 1 element. If we dequeue
     the one element, then first and last need to be set to null for the condition of an if-else
     2. Create a temporary variable to point to the current "first" value. On condition the queue has more than 1 element, we set
     it to the node the current "first" node points to, making it the new first.
     3. Clean up the temp.next by setting it equal to 0.
     4. Decrement the queue and return temp.
      */
     public Node dequeue() {
        if (length == 0) return null;
        Node temp = first;
        if (length == 1) {
            first = null;
            last = null;
        } else {
            first = temp.next;
        }
        temp.next = null;
        length--;
        return temp;
     }
}
