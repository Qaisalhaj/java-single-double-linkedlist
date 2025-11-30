package mainsinglylinkedlist;

public class MainSinglylinkedlist {

    public static void main(String[] args) {
        SinglyLinkedList x = new SinglyLinkedList();
        System.out.println("before remove from the last");
        x.addFist(1);
        x.addLast(2);
        x.addLast(3);
        x.addLast(4);
        x.addLast(5);
        x.show();
        System.out.print("the first element : ");
        System.out.println(x.first());
        System.out.print("the last element : ");
        System.out.println(x.last());
        System.out.println("");
        System.out.println("");
        System.out.println("");
        System.out.println("after");
            x.removeLast();
        
        x.show();
        System.out.println("");
        System.out.print("the last element after deleting from the last : ");
        System.out.println(x.last());
    }
    
}
