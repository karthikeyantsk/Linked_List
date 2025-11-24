 class node{
        int data;
        node next;
        node(int data){
            this.data = data;
            this.next = null;
        }
    }
public class Palindrome_SLL {
    public static void main(String[] args) {
        Palindrome_SLL obj = new Palindrome_SLL();
        // node n1 = new node(1);
        // node n2 = new node(2);
        // n1.next = n2;
        // node n3 = new node(3);
        // n2.next = n3;
        // node n4 = new node(3);
        // n3.next = n4;
        // node n5 = new node(2);
        // n4.next = n5;
        // node n6 = new node(1);
        // n5.next = n6;
        node head = new node(4);
        

        boolean res = palindrome(head);
        System.out.println(res);
    }

    private static boolean palindrome(node head){
        if(head == null || head.next == null){
            return true;
        }
        node fast = head;
        node slow = head;
        while(fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        node r = reverse(slow.next);
        node temp = head;
        node rev = r;
        while (rev != null) { 
            if(rev.data != temp.data){
                return false;
            }
            rev = rev.next;
            temp = temp.next;
        }
        return true;

    }
    private static node reverse(node head){
        node curr = head;
        node prev = null;
        while(curr != null){
            node temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        return prev;
    }
}