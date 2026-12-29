public class SortLinkedList {
    

    public static void main(String[] args){

        // Usage:
        int[] nums = {10, 20, 30, 40};
        ListNode head = buildList(nums);

        ListNode current = head;

        while (current != null) {
            System.out.print(current.val + " -> ");
            current = current.next;
        }
        System.out.println("null");

    } // end main


    public static ListNode buildList(int[] values) {
        ListNode dummy = new ListNode(0); // Placeholder node
        ListNode current = dummy;

        for (int val : values) {
            current.next = new ListNode(val); // Create and attach new node
            current = current.next;           // Move pointer forward
        }

        return dummy.next; // Return the actual head (skips the dummy node)
    } // end buildList

} // end class



