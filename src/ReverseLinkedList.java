public class ReverseLinkedList {
    static class ListNode{
        int val;
        ListNode next;

        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }

        public ListNode(int val) {
            this.val = val;
        }

        public static ListNode reverseList(ListNode head){
            ListNode prev = null;
            ListNode next;
            ListNode curr = head;

            while (curr != null){
                next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }

            return prev;
        }
    }


    public static void main(String[] args) {
        ListNode one = new ListNode(
                1, new ListNode(
                        2, new ListNode(
                                3)));
        ListNode node = one;

        while (node != null){
            System.out.print(node.val + " -> ");
            node = node.next;
        }

        node = ListNode.reverseList(one);
        System.out.println();

        while (node != null){
            System.out.print(node.val + " -> ");
            node = node.next;
        }
    }
}
