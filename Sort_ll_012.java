// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class Sort_ll_012{
    public static void main(String[] args) {
        // System.out.println("Try programiz.pro");
        // Node 
        Node n4 = new Node(1,null);
        Node n3 = new Node(2,n4);
        // n4.back = n3;
        Node n2 = new Node(0,n3);
        // n3.back = n2;
        Node n1 = new Node(1,n2);
        // n2.back = n1;
        
        print_ll(n1);
        System.out.println();
        Node head = sort_nodes(n1);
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
    public static Node sort_nodes(Node head){
        if(head == null || head.next == null) return head;
        Node temp = head;
        Node zerod = new Node(-1);
        Node oned = new Node(-1);
        Node twod = new Node(-1);
        Node zero = zerod , one = oned , two = twod;
        
        while(temp != null){
            if(temp.data == 0){
                // Node zero = new Node(0);
                zero.next = temp;
                zero = zero.next;
            }
            else if(temp.data == 1){
                // Node one = new Node(1);
                one.next = temp;
                one = one.next;
            }else{
                // Node two = new Node(2);
                two.next = temp;
                two = two.next;
            }
            temp = temp.next;
        }
        zero.next = (oned.next != null) ? oned.next : twod.next;;
        one.next = twod.next;
        two.next = null;
        return zerod.next;
    }
}