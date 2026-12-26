class Solution {
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        ListNode curr=head;
        while(curr!=null && curr.next!=null){
            ListNode next=curr.next;
            int a=curr.val;
            int b=next.val;
            while(b!=0){
                int temp=a%b;
                a=b;
                b=temp;
            }
            ListNode temp=new ListNode(a);
            curr.next=temp;
            temp.next=next;
            curr=next;
        }
        return head;
    }
}
