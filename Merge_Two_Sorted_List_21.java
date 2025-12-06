

public class Merge_Two_Sorted_List_21 {

   static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }

        // Append the remaining nodes, if any
        if (list1 != null) {
            current.next = list1;
        } else {
            current.next = list2;
        }

        return dummy.next;
    }

    // Helper function to print a linked list
    public static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.val + " ");
            current = current.next;
        }
        System.out.println();
    }

    // Main method to test the mergeTwoLists function
    public static void main(String[] args) {
        // Example 1
        ListNode list1 = new ListNode(1);
        list1.next = new ListNode(2);
        list1.next.next = new ListNode(4);

        ListNode list2 = new ListNode(1);
        list2.next = new ListNode(3);
        list2.next.next = new ListNode(4);

        System.out.println("Input:");
        System.out.print("List1: ");
        printList(list1);
        System.out.print("List2: ");
        printList(list2);

        ListNode mergedList = mergeTwoLists(list1, list2);

        System.out.println("\nOutput:");
        printList(mergedList);

        // Example 2
        ListNode list3 = null;
        ListNode list4 = null;

        System.out.println("\nInput:");
        System.out.print("List3: ");
        printList(list3);
        System.out.print("List4: ");
        printList(list4);

        ListNode mergedList2 = mergeTwoLists(list3, list4);

        System.out.println("\nOutput:");
        printList(mergedList2);

        // Example 3
        ListNode list5 = null;
        ListNode list6 = new ListNode(0);

        System.out.println("\nInput:");
        System.out.print("List5: ");
        printList(list5);
        System.out.print("List6: ");
        printList(list6);

        ListNode mergedList3 = mergeTwoLists(list5, list6);

        System.out.println("\nOutput:");
        printList(mergedList3);
    }
}
