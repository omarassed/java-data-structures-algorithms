package DoublyLinkedList;

import LinkedList.LinkedList;

public class DoublyLinkedList {

    private Node head;
    private Node tail;
    private int length;

    public DoublyLinkedList(int value) {
        Node newNode = new Node(value);
        head = newNode;
        tail = newNode;
        length = 1;
    }

    class Node {
        int value;
        Node next;
        Node prev;

        public Node(int value) {
            this.value = value;
        }
    }

    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.value);
            temp = temp.next;
        }
    }

    public void getHead() {
        System.out.println("Head: " + head.value);
    }

    public void getTail() {
        System.out.println("Tail: " + tail.value);
    }

    public void getLength() {
        System.out.println("Length: " + length);
    }

    public void append(int value) {
        Node newNode = new Node(value);
        if (length == 0) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        length++;
    }

    public Node removeLast() {
        //revised video version
        if (length == 0) {return null;}
        Node temp = tail;
        if (length == 1) {
            head = null;
            tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
            temp.prev = null;
        }
        length--;
        return temp;
        //my attempt at solution
//        if (length == 0) {return null;}
//        if (length == 1) {
//            head = null;
//            tail = null;
//            length = 0;
//            return null;
//        }
//        Node temp = tail.prev;
//        tail.prev =  null;
//        tail = temp;
//        tail.next= null;
//        length--;
//        if (length == 0) {
//            head = null;
//            tail = null;
//        }
//        return temp;
    }
    /*
    alternatively, can do this:
    Node temp = tail;
    tail = tail.prev;
    tail.next = null;
    temp.prev = null;
    length--

    basically the difference is which node is picked for temp variable, in this example, it is the current tail and we work from there.
     */

    public void prepend(int value) {

        Node newNode = new Node(value);
        if (length == 0) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        length++;
        /*  MY Solution:
        Node newNode = new Node(value);
        if (length == 0) {
            head = newNode;
            tail = newNode;
            return;
        }
        head.prev = newNode;
        newNode.next = head;
        head = newNode;
        length++;
         */
    }

    public Node removeFirst() {
        if (length == 0) {return null;}

        Node temp = head;
        if (length == 1) {
            head = null;
            tail = null;
        } else {
            head = head.next;
            head.prev = null;
            temp.next = null;
        }
        length--;
        return temp;
        /* My Solution:
        if (length == 0) {return null;}
        Node temp = head;
        if (length == 1) {
            head = null;
            tail = null;
        } else {
            head = temp.next;
            temp.next = null;
            head.prev = null;
        }
        length--;
        return temp;
         */
    }

    //the get method for a linkedlist will still work for a doublylinked list, but because we have the option to get to the desired
    //node from both ends, one end will likely be more efficient. Set a conditional to cut the DLL in half with length/2

    public Node getNode(int index) {
        Node temp = head;
        if (index < 0 || index > length) {return null;}
        if (index < length/2) {
            for (int i = 0; i < index; i++) {
                temp = temp.next;
            }
        } else {
            temp = tail;
            for (int i = length - 1; i > index; i--) {
                temp = temp.prev;
            }
        }
        return temp;
    }

    public boolean set(int index, int value) {
        if (index < 0 || index >= length) {return false;}
        Node temp = getNode(index);
        temp.value = value;
        return true;
    }

    public boolean insert(int index, int value) {
        //get the node at the index before (index - 1). set next = new node(value).
        if (index < 0 || index > length) {return false;}

        if (index == 0) {
            prepend(value);
            return true;
        } else if (index == length) {
            append(value);
            return true;
        } else {
            //my solution:
//            Node newNode = new Node(value);
//            Node temp = getNode(index - 1);
//            newNode.next = temp.next;
//            newNode.next.prev = newNode;
//            temp.next = newNode;
//            newNode.prev = temp;
//            length++;

            Node newNode = new Node(value);
            Node before = getNode(index - 1);
            Node after = before.next;

            newNode.prev = before;
            newNode.next = after;
            before.next = newNode;
            after.prev = newNode;

            return true;
        }
    }

    public Node remove(int index) {
        if (index < 0 || index >= length) {return null;}
        if (index == 0) return removeFirst();
        if (index == length - 1) return removeLast();

        Node temp = getNode(index);
        Node after = temp.next;
        Node before = temp.prev;

        before.next = after;
        after.prev = before;
        
        temp.next = null;
        temp.prev = null;
        length--;
        return temp;
    }
}
