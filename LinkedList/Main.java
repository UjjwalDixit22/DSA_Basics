package com.Ujjwal.LinkedList;

public class Main {
    public static void main(String[] args) {
        LinkedListExample list = new LinkedListExample();
//        list.insertFirst(3);
//        list.insertFirst(5);
//        list.insertFirst(8);
//        list.insertFirst(2);
//        list.insertFirst(45);
//        list.insertFirst(4);
//
//        list.display();
        list.insertLast(34);
        list.insertLast(84);
        list.insertLast(54);
        list.insertLast(44);
        list.insertAtAny(2324 , 3);
//        System.out.println(list.deleteFirst());
        list.display();
//        System.out.println(list.deleteLast());
//        list.display();
//        System.out.println(list.deleteAtanyIndex(3));
//        list.display();
    }
}
