package com.Ujjwal.LinkedList.FangQues;

public class FaangQues {
    private class Node {
        private int value;
        private Node next;

        public Node(int value) {
            this.value = value;
        }

        public Node(int value,Node next) {
            this.value = value;
            this.next = next;
        }
    }
    private Node head;
    private Node tail;
    private int size;

    public FaangQues() {
        this.size = 0;
    }
    public void insertF(int value){
    Node node = new Node(value);
    node.next = head;
    head=node;
        if(tail==null){
        tail=head;
    }
    size++;
}
    public void remDup(){
        Node node = head;
        while(node.next!=null){
            if(node.value == node.next.value){
                node.next= node.next.next;
                size--;
            }else{
                node = node.next;
            }
        }
        tail=node;
        tail.next=null;
    }
    public void insertLast(int val){
        if(tail==null){
            insertF(val);
            return;
        }
        Node node = new Node(val);
        tail.next=node;
        tail=node;
        size++;
    }
    public void display(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.value+" -> ");
            temp=temp.next;
        }
        System.out.println("End");
    }
//    Merge
    public static  FaangQues merge(FaangQues first, FaangQues second){
        Node f = first.head;
        Node s = second.head;
        FaangQues ans = new FaangQues();
        while(f!=null && s!=null){
            if(f.value < s.value){
                ans.insertLast(f.value);
                f=f.next;
            }else{
                ans.insertLast(s.value);
                s=s.next;
            }
        }
        while (f!=null){
            ans.insertLast(f.value);
            f=f.next;
        }
        while (s!=null){
            ans.insertLast(s.value);
            s=s.next;
        }
        return ans;
    }

    public static void main(String[] args) {
        FaangQues ll2 = new FaangQues();
        FaangQues f = new FaangQues();
        FaangQues s = new FaangQues();
        f.insertLast(1);
        f.insertLast(3);
        f.insertLast(5);
        s.insertLast(1);
        s.insertLast(2);
        s.insertLast(9);
        s.insertLast(14);
        FaangQues ans = FaangQues.merge(f,s);
        ans.display();
//        ll2.insertF(5);
//        ll2.insertF(5);
//        ll2.insertF(56);
//        ll2.insertLast(1);
//        ll2.insertLast(1);
//        ll2.insertLast(12);
//        ll2.insertLast(12);
//        ll2.insertLast(145);
//        ll2.insertLast(135);
//        ll2.display();
//        ll2.remDup();
//        ll2.display();


//        merge


    }
}
