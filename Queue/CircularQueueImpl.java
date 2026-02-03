
class Queue2 {

    public int arr[] = new int[10001];
    public int front;
    public int rear;

    Queue2() {

        front = rear = -1;
    }

    public void enQueue(int data) {

        if ((front == 0 && rear == arr.length - 1) || (front == rear + 1)) {
            System.out.println("Queue is full");
            return;
        } else if (front == -1) {
            front = rear = 0;
        } else if (rear == arr.length - 1 && front != 0) {
            rear = 0;
        } else {
            rear++;
        }
        arr[rear] = data;
    }


    public void deQueue() {

        if (front == -1) {
            System.out.println("Queue is empty");
            return;
        }
        int ans = arr[front];
        arr[front] = -1;
        if (front == rear) {
            front = rear = -1;
        } else if (front == arr.length - 1) {
            front = 0;
        } else {
            front++;
        }
    }


    public void display() {

        if (front == -1) {
            System.out.println("Queue is empty");
        } else {
            int temp = front;
            do {
                System.out.print(arr[temp] + " ");
                temp = (temp + 1) % arr.length;
            } while (temp != rear);
            System.out.println();
        }
    }
}

public class CircularQueueImpl {
    public static void main(String[] args) {
        Queue2 a = new Queue2();
        a.enQueue(1);
        a.enQueue(2);
        a.enQueue(3);
        a.display();
        System.out.println(" ");
        a.deQueue();
        a.deQueue();
        a.display();
    }
}


