package doublylinkedlist;

public class App {
    public static void main(String[] args) {
        DoublyLinkedList myDLL = new DoublyLinkedList(1);

       myDLL.append(2);
       myDLL.append(3);
       myDLL.printList();
        System.out.println();
        myDLL.prepend(0);
        System.out.println();
        myDLL.set(0,0);
        System.out.println();
        myDLL.printList();
        System.out.println(
        );
        myDLL.insert(1, 10);
        myDLL.printList();
        System.out.println();
        myDLL.remove(1);
        myDLL.printList();
    }
}
