public class DLLReverse {
    private static node reverse_dll(node head){
        node curr = head;
        node prev = null;
        // node temp = head.next;
        while (curr!= null) { 
            node temp = curr.next;
            curr.prev = temp;
            curr.next = prev;
            prev = curr;
            curr = temp;
            if(temp != null){
                temp = temp.next;
            }
        }
        return prev;
    }
    private static void print(node head){
        node temp = head;
        while(temp != null){
            System.out.println(temp.data+ " ");
            temp = temp.next;
        }

    }
    public static void main(String[] args) {
        node head = new node(1);
        node head2= new node(2);
        head.next = head2;
        head2.prev = head;
        node head3 = new node(3);
        head2.next = head3;
        head3.prev = head2;
        DLLReverse d = new DLLReverse();
        node head4 = d.reverse_dll(head);
        print(head4);
    }
}
class node{
    int data;
    node prev;
    node next;
    node(int data){
        this.data = data;
        this.prev = null;
        this.next = null;
     }   
}
