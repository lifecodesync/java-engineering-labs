class IntersectionOfTwoLinkedLists {
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    static ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA, b = headB;
        while (a != b) {
            a = (a == null) ? headB : a.next;
            b = (b == null) ? headA : b.next;
        }
        return a;
    }

    public static void main(String[] args) {
        ListNode common = new ListNode(8);
        ListNode a = new ListNode(4); a.next = common;
        ListNode b = new ListNode(5); b.next = new ListNode(6); b.next.next = common;
        System.out.println(getIntersectionNode(a, b).val);
    }
}
