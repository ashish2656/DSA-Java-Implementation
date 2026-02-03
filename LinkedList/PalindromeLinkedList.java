


// NODE2 class representing each node in the linked list
class NODE2 {
    int data;
    NODE2 next;

    NODE2(int data) {
        this.data = data;
        this.next = null;
    }
}

public class PalindromeLinkedList {
    // Function to check if the linked list is a palindrome
    public static boolean isPalindrome(NODE2 head) {
        if (head == null) {
            return true;
        }

        // Find the end of first half and reverse second half.
        NODE2 firstHalfEnd = endOfFirstHalf(head);
        NODE2 secondHalfStart = reverseList(firstHalfEnd.next);

        // Check whether or not there's a palindrome.
        boolean result = true;
        NODE2 firstPosition = head;
        NODE2 secondPosition = secondHalfStart;
        while (result && secondPosition != null) {
            if (firstPosition.data != secondPosition.data) {
                result = false;
            }
            firstPosition = firstPosition.next;
            secondPosition = secondPosition.next;
        }

        // Restore the list and return the result.
        firstHalfEnd.next = reverseList(secondHalfStart);
        return result;
    }

    // Function to find the end of first half of the linked list
    public static NODE2 endOfFirstHalf(NODE2 head) {
        NODE2 slow = head;
        NODE2 fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // Function to reverse a linked list
    public static NODE2 reverseList(NODE2 head) {
        NODE2 previous = null;
        NODE2 current = head;
        while (current != null) {
            NODE2 nextTemp = current.next;
            current.next = previous;
            previous = current;
            current = nextTemp;
        }
        return previous;
    }

    public static void main(String[] args) {
        NODE2 head = new NODE2(1);
        head.next = new NODE2(2);
        head.next.next = new NODE2(3);
        head.next.next.next = new NODE2(2);
        head.next.next.next.next = new NODE2(1);


        System.out.println(isPalindrome(head)); // Output: true
    }
}


