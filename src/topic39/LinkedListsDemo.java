public class LinkedListsDemo {
    static class ListNode { int val; ListNode next; ListNode(int v){val=v;} }

    static ListNode reverse(ListNode head){
        ListNode prev=null, cur=head;
        while(cur!=null){ ListNode nxt=cur.next; cur.next=prev; prev=cur; cur=nxt; }
        return prev;
    }

    static ListNode fromArray(int[] a){
        ListNode dummy = new ListNode(0), tail=dummy;
        for(int v: a){ tail.next = new ListNode(v); tail = tail.next; }
        return dummy.next;
    }

    static String toString(ListNode h){
        StringBuilder sb=new StringBuilder();
        for(ListNode p=h;p!=null;p=p.next){ if(sb.length()>0) sb.append("->"); sb.append(p.val); }
        return sb.toString();
    }

    public static void main(String[] args){
        ListNode head = fromArray(new int[]{1,2,3,4});
        System.out.println("orig=" + toString(head));
        head = reverse(head);
        System.out.println("reversed=" + toString(head));
    }
}
