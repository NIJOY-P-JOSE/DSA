class Solution {
    public ListNode partition(ListNode head, int x) {

        // Create two dummy nodes
        ListNode smallDummy = new ListNode(0);
        ListNode largeDummy = new ListNode(0);

        // Tail pointers for both lists
        ListNode sTail = smallDummy;
        ListNode lTail = largeDummy;

        // Traverse the original linked list
        while(head != null){

            // Save the next node before changing links
            ListNode nextNode = head.next;

            // Disconnect the current node
            head.next = null;

            // Add node to the smaller list
            if(head.val < x)
            {
                sTail.next = head;
                sTail = sTail.next;
            }
            else{
                // Add node to the greater/equal list
                lTail.next = head;
                lTail = lTail.next;
            }

            // Move to the next original node
            head = nextNode;
        }

        // Connect both lists
        sTail.next = largeDummy.next;

        // Return the actual head
        return smallDummy.next;
    }
}
