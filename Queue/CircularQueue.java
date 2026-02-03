

class Circular_Queue {
    int size;
    int front;
    int rear;
    int arr[];

    Circular_Queue() {
        size = 100;
        arr = new int[size];
        front = rear = -1;
    }

    public void enqueue(int d) {
        if ((rear == size - 1 && front == 0) || (rear == front - 1)) {
            System.out.println("Queue is full");
        } else if (front == -1) {
            front = rear = 0;
            arr[front] = d;
        } else if (rear == size - 1 && front != 0) {
            rear = 0;
            arr[rear] = d;
        } else {
            rear++;
            arr[rear] = d;
        }
    }

    public void dequeue() {
        if (front == -1) {
            System.out.println("Queue is empty");
        } else {
            int ans = arr[front];
            arr[front] = -1;
            if (front == rear) {
                front = rear = -1;
            } else if (front == size - 1) {
                front = 0;
            } else {
                front++;
            }
        }
    }

    public void display() {
        if (front == -1) {
            System.out.println("Queue is empty");
        } else if (rear >= front) {
            for (int i = front; i <= rear; i++) {
                System.out.println(arr[i] + "");
            }
        } else {
            for (int i = front; i < size; i++) {
                System.out.println(arr[i] + "");
            }
            for (int i = 0; i <= rear; i++) {
                System.out.println(arr[i] + "");
            }
        }
    }
}

public class CircularQueue {
    public static void main(String[] args) {
        Circular_Queue Q = new Circular_Queue();
        Q.enqueue(1);
        Q.enqueue(2);
        Q.enqueue(3);
        Q.display();
        Q.dequeue();
        Q.display();
    }
}


