class Node{
    int key;
    Node next;
    Node prev;

    Node(){
    }

    Node(int key){
        this.key=key;
        this.next=null;
        this.prev=null;
    }
}


class Linkedlist{
    private Node head;
    
    public Linkedlist(){
        this.head = null;
    }
    public void traverse(){
        Node x = this.head;
        while(x !=null){
            System.out.print(x.key + "\t");
            x = x.next;
        }
    }

    public Node search(int k){
        Node x = this.head;
        while(x !=null && x.key !=k) {
            x = x.next;
        }
        return x;
        }

    public  void insert(Node x){
        x.next = this.head;
        if(this.head!=null)this.head.prev=x;
        x.prev = null;
        this.head = x;
    }

    public void delete(Node x){
        if (x.prev!=null){x.prev.next= x.next;}
        else{ this.head = x.next;}
        if (x.next!=null){x.next.prev = x.prev;}
    }

    public void delete(int k){
        Node x = search(k);
        if(x!=null)delete(x);
    }

}


public class LinkedListDemo {
    static void main(String[] args) {
        Linkedlist L1 = new Linkedlist();
        L1.insert(new Node(10));
        L1.insert(new Node(15));
        L1.insert(new Node(16));
        L1.insert(new Node(17));
        L1.insert(new Node(18));
        L1.traverse();
        System.out.println();
        L1.delete(3);
        L1.delete(10);
        L1.delete(15);
        System.out.println();
        L1.traverse();
    }
}
