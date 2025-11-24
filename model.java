// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class model {
    public static void main(String[] args) {
        // Node n5 = new Node(5,null);
        // Node n4 = new Node(4,null);
        // Node n3 = new Node(3,n4);
        // n4.back = n3;
        Node n2 = new Node(2,null);
        // n3.back = n2;
        Node n1 = new Node(1,n2);
        // n2.back = n1;
        
        // print_ll(n1);
        // System.out.println();
        // Node head = delete_position(n1,4);
        // print_ll(head);
        // System.out.println();
        // delete_node(n1.next.next);
        // print_ll(n1);
        // Node head = insert_last(n1,2);
        Node head = deleteMiddle(n1);
        print_ll(head);
    }
    public static void print_ll(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }
   
    static class Node{
        int data;
        Node next;
        // Node back;

        Node(int data1,Node next1){
            this.data = data1;
            this.next = next1;
            // this.back = back1;
        }
        Node(int data1){
            this.data = data1;
            this.next = null;
            // this.back = null;
        }
    }
    public static Node deleteMiddle(Node head) {
        Node slow = head;
        Node fast = head;
        Node prev = null;
        while(fast != null && fast.next != null){
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        System.out.println(prev.data);
        System.out.println(slow.data);
        prev.next = slow.next;
        return head;
    }
}