import java.util.*;

class CircularQueue {
    int[] queue;
    int front, rear, size;

    public CircularQueue(int capacity) {
        queue = new int[capacity];
        front = -1;
        rear = -1;
        size = capacity;
    }

    boolean isFull() {
        return (front == (rear + 1) % size);
    }

    boolean isEmpty() {
        return (front == -1);
    }

    public void enqueue(int data) {
        if (isFull()) {
            System.out.println("Queue is Full!");
        } else {
            if (isEmpty()) front = 0;
            rear = (rear + 1) % size;
            queue[rear] = data;
            System.out.println("Inserted: " + data);
        }
    }

    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is Empty!");
        } else {
            System.out.println("Deleted: " + queue[front]);
            if (front == rear) {
                front = rear = -1; // reset queue
            } else {
                front = (front + 1) % size;
            }
        }
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is Empty!");
        } else {
            System.out.print("Queue: ");
            int i = front;
            while (true) {
                System.out.print(queue[i] + " ");
                if (i == rear) break;
                i = (i + 1) % size;
            }
            System.out.println();
        }
    }
}

public class CircularQueueDemo {
    public static void main(String[] args) {
        CircularQueue cq = new CircularQueue(5);

        cq.enqueue(10);
        cq.enqueue(20);
        cq.enqueue(30);
        cq.enqueue(40);
        cq.display();

        cq.dequeue();
        cq.dequeue();
        cq.display();

        cq.enqueue(50);
        cq.enqueue(60);
        cq.display();
    }
}