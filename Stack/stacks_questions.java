class Stacks {
    int top;
    int[] arr;
    int capacity;

    Stacks(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        top = -1;
    }

    public void push(int data) {
        if (top == capacity - 1) {
            System.out.println("Stack is overflow");
        } else {
            arr[++top] = data;
        }
    }

    public void pop() {
        if (top == -1) {
            System.out.println("Stack is empty");
        } else {
            top--;
        }
    }

    public int getTop() {
        if (top != -1) {
            return arr[top];
        } else {
            System.out.println("Stack is empty");
            return -1; // Sentinel value to indicate empty stack
        }
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int size() {
        return top + 1;
    }

    public void printStack() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }

        System.out.print("Stack elements: ");
        for (int i = top; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}

public class stacks_questions {
    // Function to delete the middle element of the stack
    public static void deleteMiddle(Stacks s, int currentIndex) {
        if (s.isEmpty()) {
            return;
        }

        int middleIndex = s.size() / 2;

        // Base case: If we are at the middle index
        if (currentIndex == middleIndex) {
            s.pop();
            return;
        }

        // Save the top element
        int num = s.getTop();

        // Remove the top element
        s.pop();

        // Recursive call to reach the middle element
        deleteMiddle(s, currentIndex + 1);

        // After recursion, if not at middle, push the saved element back
        if (currentIndex != middleIndex) {
            s.push(num);
        }
    }

    public static void main(String[] args) {
        Stacks st = new Stacks(10);

        // Pushing elements onto the stack
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);

        System.out.println("Stack before deletion:");
        st.printStack();

        // Delete the middle element
        deleteMiddle(st, 0);

        System.out.println("Stack after deletion:");
        st.printStack();
    }
}
