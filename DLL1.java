public class DLL1{
    public static void main(String[] args) {
        Node n3 = new Node(10,null,null);
        Node n2 = new Node(20,n3,null);
        n3.back = n2;
        Node n1 = new Node(30,n2,null);
        n2.back = n1;

        // Node head = delete_first(n1);
        // print(head);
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
    // public static Node delete_first(Node head){

    // }
}