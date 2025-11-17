package com.datastructures.linkedlist;

public class SinglyLinkedList {
    public Node head;
    public Node tail;
    public int size;


    //Time complexity : O(1)
    //space complexity: O(1)
    public Node createSinglyLinkedList(int nodeValue){

        //initialize head node
        head= new Node();

        //create a instance of Node class
        Node node= new Node();

        //next reference to null because there is only one node in linked list.
        node.next= null;

        //setting value to node
        node.value= nodeValue;

        //reference head & tail to this node
        head= node;
        tail= node;
        size =1;
        return head;
    }

    //Insert method SinglyLinkedList

    //Time complexity:  O(n)
    public void insertLinkedList(int nodeValue, int location){
        //create a node and set the nodeValue
        Node node = new Node();
        node.value= nodeValue;

        //check LinkedList created or not
        if( head == null) {  //if not create a singlylinkedlist first
            createSinglyLinkedList(nodeValue);
            return;
        } else if (location==0) {
            //insert at beginning of singlylinkedlist

            //here setting the first node reference to newly create node.
            node.next = head;
            //setting newly create node reference to head
            head = node;

        } else if (location >= size){
            //insert at end of singlylinkedlist

            //set the newly created node next reference to null (becoz every last node next reference willl be null
            node.next = null;

            //setting the last node points to newly created node.
            tail.next = node;

            //make the tail points to last/newly created node
            tail = node;
        } else {
            //insert at midle of singlylinkedlist
            Node tempNode = head;
            int index = 0;

            //travers to node before target location ( location -1)
            //let say if we want to insert at index 4 then travers to index 3 (4-1)
            while (index < location -1 ){
                tempNode = tempNode.next;
                index++;
            }
            //tempNode = target location before node

            //save the target location next node
            Node nextNode = tempNode.next;

            //set the before node next to newly created node
            tempNode.next = node;

            //set the newly created node next to next node.
            node.next = nextNode;
        }
        size++;
    }

    //singlyLinkedList Traversal
    //Time complexity : O(n)
    // space complexity : O(1)
    public void traverseSinglyLinkedList(){

        if(head == null){
            System.out.println("SLL does not exist");

        }else {
            Node tempNode = head;
            for (int i = 0; i < size; i++) {
                System.out.print(tempNode.value);
                if (i != size - 1) {
                    System.out.print(" -> ");
                }
                tempNode = tempNode.next;
            }
        }
        System.out.println("\n");

    }

}
