import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public ListNode reverseList(ListNode head) {
        if (head == null) return null;

        Deque<ListNode> stack = new ArrayDeque<>();
        ListNode curr = head;
        while (curr != null) {
            stack.push(curr);
            curr = curr.next;
        }

        ListNode newHead = stack.pop();
        curr = newHead;
        while (!stack.isEmpty()) {
            curr.next = stack.pop();
            curr = curr.next;
        }
        curr.next = null;

        return newHead;
    }
}
