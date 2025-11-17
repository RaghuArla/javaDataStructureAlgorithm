package com.datastructures.linkedlist;

public class MainLinkedList {
    public static void main(String[] args) {
        SinglyLinkedList sl = new SinglyLinkedList();
        sl.createSinglyLinkedList(5);
        System.out.println(sl.head.value);

        //beginning of singlyLinkedList
        sl.insertLinkedList(6, 0);
        sl.insertLinkedList(4, 2);
        sl.insertLinkedList(2, 1);
        sl.insertLinkedList(1, 3);

        System.out.println(sl.head.value);

        //traverse singlylinkedList
        sl.traverseSinglyLinkedList();


    }
}
