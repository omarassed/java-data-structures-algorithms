package LinkedList;

public class Main {
    public static void main(String args[]) {
        LinkedList myLinkedList = new LinkedList(1);
        myLinkedList.append(2);
        myLinkedList.append(3);
        myLinkedList.append(4);
        myLinkedList.append(5);
        myLinkedList.append(6);
        myLinkedList.append(7);
        myLinkedList.append(8);

        myLinkedList.printList();
        System.out.println("\n");

//        myLinkedList.printList();
//        myLinkedList.append(3);
//        myLinkedList.append(2);
//        myLinkedList.append(2);
//
//        myLinkedList.prepend(5);
//        System.out.println("\n");
//
//        System.out.println("\n");
//        myLinkedList.set(3, 7);
//
//
//        myLinkedList.insert(2, 10);
//        System.out.println("\n");
//        myLinkedList.printList();
//        myLinkedList.remove(6);
        System.out.println(myLinkedList.findKthFromEnd(9).value);


    }
}
