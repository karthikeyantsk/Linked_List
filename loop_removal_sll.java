public class loop_removal_sll {
    private static node loop_rem(node head){
        node s = head;
        node f = head;
        int cnt = 0;
        int ans = 0;
        int ans1 =0;
        while(f!=null && f.next!=null){
            s= s.next;
            f = f.next.next;
            cnt++;
            if(s==f){
                ans = cnt;
                f = head;
                break;
            }
        }
        int cnt1=0;
        while(f!=null && f.next != null){
            s= s.next;
            f= f.next;
            cnt1++;
            if(s == f){
                ans1 = cnt1;
                break;
            }
        }
        int len = ans+ans1;
        s= head;
        int c=0;
        while(s != null){
            if(c == len){
                s.next = null;
            }
            c++;
            s=s.next;
        }
        return head;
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
        node head2 = new node(2);
        head.next = head2;
        node head3 = new node(3);
        head2.next = head3;
        node head4 = new node(4);
        head3.next = head4;
        node head5 = new node(6);
        head4.next = head5;
        head5.next = head;
        loop_removal_sll s= new loop_removal_sll();
        node head7= s.loop_rem(head);
        print(head7);
        // System.out.println();
    }
}
class node{
    int data;
    node next;
    node(int data){
        this.data = data;
        this.next = null;
    }
}