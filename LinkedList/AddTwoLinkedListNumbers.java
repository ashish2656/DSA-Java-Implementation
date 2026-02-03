//need repair
class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

class AddTwoLinkedListNumbers {
    public static ListNode reverseList(ListNode head) {
        ListNode previous = null;
        ListNode current = head;
        while (current != null) {
            ListNode nextTemp = current.next;
            current.next = previous;
            previous = current;
            current = nextTemp;
        }
        return previous;
    }

    public static ListNode[] insertAtTail(ListNode head, ListNode tail, int data) {
        ListNode newNode = new ListNode(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        return new ListNode[] {head, tail};
    }

    public static ListNode addLists(ListNode l1, ListNode l2) {
        int carry = 0;
        ListNode anshead = null;
        ListNode anstail = null;
        while (l1 != null && l2 != null) {
            int sum = l1.val + l2.val + carry;
            int digit = sum % 10;
            ListNode[] result = insertAtTail(anshead, anstail, digit);
            anshead = result[0];
            anstail = result[1];
            carry = sum / 10;
            l1 = l1.next;
            l2 = l2.next;
        }
        while (l1 != null) {
            int sum = l1.val + carry;
            int digit = sum % 10;
            ListNode[] result = insertAtTail(anshead, anstail, digit);
            anshead = result[0];
            anstail = result[1];
            carry = sum / 10;
            l1 = l1.next;
        }
        while (l2 != null) {
            int sum = l2.val + carry;
            int digit = sum % 10;
            ListNode[] result = insertAtTail(anshead, anstail, digit);
            anshead = result[0];
            anstail = result[1];
            carry = sum / 10;
            l2 = l2.next;
        }
        while (carry != 0) {
            int sum = carry;
            int digit = sum % 10;
            ListNode[] result = insertAtTail(anshead, anstail, digit);
            anshead = result[0];
            anstail = result[1];
            carry = sum / 10;
        }
        return anshead;
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        l1 = reverseList(l1);
        l2 = reverseList(l2);
        ListNode ans = addLists(l1, l2);
        ans = reverseList(ans);
        return ans;
    }

    public static int[] display(ListNode head) {
        int count = 0;
        ListNode temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        int[] result = new int[count];
        temp = head;
        for (int i = 0; i < count; i++) {
            result[i] = temp.val;
            temp = temp.next;
        }
        return result;
    }

    public static void main(String[] args) {
        ListNode l1 = new ListNode(2);
        l1.next = new ListNode(3);
        ListNode l2 = new ListNode(3);
        l2.next = new ListNode(7);
        l2.next.next = new ListNode(8);
        AddTwoLinkedListNumbers solution = new AddTwoLinkedListNumbers();
        ListNode ans = solution.addTwoNumbers(l1, l2);
        int[] result = display(ans);
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}


