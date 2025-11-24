    class node{
            int data;
            node next;
            node(int data){
                this.data = data;
                this.next = null;
            }
        }
    public class rotate_k_times_sll {
        public static void main(String[] args) {
            node n1 = new node(1);
            node n2 = new node(2);
            n1.next = n2;
            node n3 = new node(3);
            n2.next = n3;
            node n4 = new node(4);
            n3.next = n4;
            node n5 = new node(5);
            n4.next = n5;
            // node n6 = new node(1);
            // n5.next = n6;
            node head = n1;
            node res = rotate_k_times(head,5);
            node temp = res;
            while(temp != null){
                System.out.print(temp.data+" ");
                temp = temp.next;
            }
        }
        private static node rotate_k_times(node head,int k){
            if(head == null || head.next == null){
                return head;
            }
            int len = length(head);
            k = k % len;
            if(k==0){
                return head;
            }
            node temp1 = head;
            node temp = head;
            int cnt = 0;
            while(cnt < k-1 && temp != null){
                cnt++;
                temp = temp.next;
            }
            // if(temp == null || temp.next == null){
            //     return head;
            // }
            node org_head = temp.next;
            temp.next = null;
            node temp2 = org_head;
            while(temp2.next != null){
                temp2 = temp2.next;
            }
            temp2.next = temp1;
            return org_head;
        }
        private static int length(node head){
            node temp = head;
            int len = 0;
            while(temp != null){
                len++;
                temp = temp.next;
            }
            return len;
        }
    }
