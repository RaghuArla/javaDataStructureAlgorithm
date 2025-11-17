package com.datastructures.linkedlist;

import java.util.ArrayList;
import java.util.List;

class LinkedList {

    List<Node> head = new ArrayList<Node>();

    public void add(Node node) {
        head.add(node);
    }

    public void getNode(int i) {
        head.get(i);
    }
}

public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.add(new Node());
        list.add(new Node());
        list.getNode(1);

    }
}
