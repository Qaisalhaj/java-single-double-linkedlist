package maindoublylinkedlist;

public class Maindoublylinkedlist {

    public static void main(String[] args) {
        
        DoublyLinkedList x = new DoublyLinkedList();
        x.addFirst(1);
        x.addFirst(4);
        x.addFirst(5);
        x.addLast(6);
        System.out.println(x.first());
        System.out.println(x.last());
        x.show();
    
}
}