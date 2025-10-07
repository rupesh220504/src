package Doubly_Linked_List;

public class Main {
    public static void main(String[] args) {

        DLL list = new DLL();

        list.insertFirst(34);
        list.insertFirst(23);
        list.insertFirst(56);
        list.insertFirst(87);
        list.insertFirst(30);

        list.insertLast(99);

        list.insert(56,33);

        list.display();
    }

}
