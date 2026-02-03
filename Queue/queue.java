import  java.util.Collections;

class Queue1 {
    public int arr[];
    public int front;
    public int rear;
   public int size;

    Queue1() {
        size = 100000;
        arr = new int[size];
        front = 0;
        rear = 0;
    }

    public  void enQueue(int data) {
        if (rear == size) {
            System.out.println("your Queue is full cannot insert the element");
            return;
        }

        arr[rear] = data;
        rear++;
    }

    public  void deQueue() {
        if (front == size) {
            System.out.println("there is no element to pop");
        }
        arr[front] = -1;
        front++;
        if (front == rear) {
            front = 0;
            rear = 0;
        }

    }

    public  void display() {
        if (front == rear) {
            System.out.println("no element to display");
        } else {
            for (int i = front; i <= rear; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}



public class queue extends Queue1{
public static void main(String[] args)
{
Queue1 Q = new Queue1();
    Q.enQueue(1);
    Q.enQueue(2);
    Q.enQueue(3);
    Q.enQueue(4);
    Q.enQueue(1);
    Q.enQueue(2);
    Q.enQueue(3);
    Q.enQueue(4);

    Q.display();
    System.out.println();
    Q.deQueue();
    Q.deQueue();
    Q.deQueue();

    Q.display();



}
}
