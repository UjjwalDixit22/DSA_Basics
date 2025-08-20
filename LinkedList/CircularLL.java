package com.Ujjwal.LinkedList;

public class CircularLL {
    private  Node head;
    private  Node tail;

    public CircularLL() {
        this.head = null;
        this.tail = null;
    }
    public void  insert (int val){
        Node node = new Node(val);
        if(head==null){
            head = node;
            tail=node;
        }
        tail.next = node;
        node.next=head;
        tail=node;
    }
        public void delete(int val) {
            Node node = head;
            if (node == null) {
                return;
            }

            if (head == tail){
                head = null;
                tail = null;
                return;
            }

            if (node.val == val) {
                head = head.next;
                tail.next = head;
                return;
            }

            do {
                Node n = node.next;
                if (n.val == val) {
                    node.next = n.next;
                    break;
                }
                node = node.next;
            } while (node != head);

        }
    public void display(){
        Node node = head;
        if(head != null){
            do{
                System.out.print(node.val + "->");
                node=node.next;
            }while(node != head);
        }
    }


    private class Node{
        int val;
        Node next;
        public Node(int val) {
            this.val = val;
        }

        public Node(int val, Node next) {
            this.val = val;
            this.next = next;
        }
    }


    public static void main(String[] args) {
        CircularLL list = new CircularLL();
        list.insert(34);
        list.insert(33);
        list.insert(45);
        list.display();
        list.delete(33);
        list.display();
    }
}
