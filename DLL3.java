
// Online Java Compiler
// Use this editor to write, compile and run your Java code online

public class DLL3 {
    public static void main(String[] args) {
        Node n4 = new Node(5,null,null);
        Node n3 = new Node(10,n4,null);
        n4.back = n3;
        Node n2 = new Node(20,n3,null);
        n3.back = n2;
        Node n1 = new Node(30,n2,null);
        n2.back = n1;
        
        // print_ll(n1);
        // System.out.println();
        // Node head = delete_position(n1,4);
        // print_ll(head);
        // System.out.println();
        // delete_node(n1.next.next);
        // print_ll(n1);
        // Node head = insert_before_last(n1,2);
        // print_ll(head);
        
        Node head = insert_after_head(n1,100);
        print_ll(head);
    }
    public static void print_ll(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        // return temp;
    }
   
    static class Node{
        int data;
        Node next;
        Node back;

        Node(int data1,Node next1,Node back1){
            this.data = data1;
            this.next = next1;
            this.back = back1;
        }
        Node(int data1){
            this.data = data1;
            this.next = null;
            this.back = null;
        }
    }
    public static Node delete_first(Node head){
        if(head == null || head.next == null){
            return null;
        }
         Node prev= head;
        head = head.next;
        head.back = null;
        prev.next = null;
        return head;
    }
    public static Node delete_last(Node head){
        if(head == null || head.next == null){
            return null;
        }
        Node temp = head;
        while(temp.next.next != null){
            temp = temp.next;
        }
        temp.next.back = null;
        temp.next = null;
        return head;
    }
    public static Node delete_position(Node head,int pos){
        Node temp = head;
        int cnt = 0;
        while(temp != null){
            cnt++;
            if(cnt == pos){
                break;
            }
            temp= temp.next;
        }
        
        Node front = temp.next;
        Node prev = temp.back;
        
        if (temp == null) {
            System.out.println("Invalid position");
            return head;
        }
        if(prev == null && front == null){
            System.out.println("There is only one node,Deleted");
            return null;
        }
        else if(prev == null){
            return delete_first(head);
        }
        else if(front == null){
            return delete_last(head);
        }
        else{
            prev.next = front;
            front.back = prev;
            temp.next = null;
            temp.back = null;
        }
        return head;
    }
    public static void delete_node(Node temp){
        Node prev = temp.back;
        Node front = temp.next;
        
        if(front == null){
            temp.back = null;
            prev.next = null;
            return;
        }
        prev.next = front;
        front.back = prev;
        temp.next = temp.back = null;
    }
    public static Node insert_first(Node head,int value){
        if(head == null){
            return new Node(value);
        }
        Node newnode = new Node(value,head,null);
        head.back = newnode;
        head = newnode;
        return head;
    }
    public static Node insert_last(Node head, int value){
        if(head == null){
            return new Node(value);
        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        Node newnode = new Node(value,null,null);
        temp.next = newnode;
        // temp = newnode;
        newnode.back = temp;
        return head;
    }
    public static Node insert_before_last(Node head, int value){
        if(head == null){
            // return new Node(value);
            System.out.println("Not possible to insert");
        }
        if(head.next == null){
            // Node newnode = new Node(val);
            // newnode.next = head;
            return insert_first(head,value);
        }
        Node newnode = new Node(value);
        Node temp = head;
        while(temp.next.next != null){
            temp = temp.next;
        }
        Node front = temp.next;
        
        newnode.next = front;
        front.back = newnode;
        temp.next = newnode;
        newnode.back = temp;
        return head;
    }
    public static Node insert_after_head(Node head, int value){
        if(head == null){
            System.out.println("Not possible to insert");
        }
        Node temp = head.next;
        Node newnode = new Node(value,temp,head);
        head.next = newnode;
        temp.back = newnode;
        return head;
    }
    
    
}