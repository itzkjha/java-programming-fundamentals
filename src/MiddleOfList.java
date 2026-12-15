// Exercise 3: Two-Pointer Middle of Linked List

public class MiddleOfList {

    // Single traversal using slow/fast (two-pointer) technique.
    // slow moves 1 step, fast moves 2 steps.
    // When fast reaches the end, slow is at the middle.
    public static <T> Node<T> findMiddle(Node<T> head) {
        if (head == null) {
            return null;
        }

        Node<T> slow = head; // moves 1 step at a time
        Node<T> fast = head; // moves 2 steps at a time

        while (fast != null && fast.next != null) {
            slow = slow.next;       // 1 step
            fast = fast.next.next;  // 2 steps
            if (slow == fast) {
                throw new IllegalArgumentException("List must be acyclic");
            }
        }

        return slow; // slow is now at the middle node
    }

    public static void main(String[] args) {
        // Build a sample list: 1 -> 2 -> 3 -> 4 -> 5
        Node<Integer> head = new Node<>(1);
        head.next = new Node<>(2);
        head.next.next = new Node<>(3);
        head.next.next.next = new Node<>(4);
        head.next.next.next.next = new Node<>(5);

        Node<Integer> middle = findMiddle(head);
        System.out.println("Middle node (odd length 5): " + middle.data); // Expected: 3

        // Even length list: 1 -> 2 -> 3 -> 4
        Node<Integer> head2 = new Node<>(1);
        head2.next = new Node<>(2);
        head2.next.next = new Node<>(3);
        head2.next.next.next = new Node<>(4);

        Node<Integer> middle2 = findMiddle(head2);
        System.out.println("Middle node (even length 4): " + middle2.data); // Expected: 3 (second middle)
    }
}
