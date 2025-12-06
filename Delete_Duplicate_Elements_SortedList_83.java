public class Delete_Duplicate_Elements_SortedList_83 {
    // ListNode class definition
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
        }
    }

    public static class Solution {
        /**
         * Removes duplicates from a sorted linked list.
         */
        public ListNode deleteDuplicates(ListNode head) {
            if (head == null) {
                return head; // or throw an exception, depending on the desired behavior
            }
            ListNode currNode = head;
            while (currNode != null && currNode.next != null) {
                if (currNode.val == currNode.next.val) {
                    currNode.next = currNode.next.next;
                } else {
                    currNode = currNode.next;
                }
            }
            return head;
        }

        public static void main(String[] args) {
            Solution solution = new Solution();

            // Create a sample linked list: 1 -> 1 -> 2 -> 3 -> 3 -> 4
            ListNode head = new ListNode(1);
            head.next = new ListNode(1);
            head.next.next = new ListNode(2);
            head.next.next.next = new ListNode(3);
            head.next.next.next.next = new ListNode(3);
            head.next.next.next.next.next = new ListNode(4);

            // Print the original linked list
            System.out.print("Original list: ");
            ListNode curr = head;
            while (curr != null) {
                System.out.print(curr.val + " ");
                curr = curr.next;
            }
            System.out.println();

            // Remove duplicates
            head = solution.deleteDuplicates(head);

            // Print the resulting linked list
            System.out.print("After removing duplicates: ");
            curr = head;
            while (curr != null) {
                System.out.print(curr.val + " ");
                curr = curr.next;
            }
            System.out.println();
        }
    }
}
