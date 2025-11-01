import java.util.*;

class ArrayQueue {
    int[] queue;
    int front, rear, size;

    public ArrayQueue(int capacity) {
        queue = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == queue.length;
    }

    public void enqueue(int data) {
        if (isFull()) {
            System.out.println("Queue is Full!");
        } else {
            rear++;
            queue[rear] = data;
            size++;
            System.out.println("Enqueued: " + data);
        }
    }

    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is Empty!");
        } else {
            System.out.println("Dequeued: " + queue[front]);
            front++;
            size--;
        }
    }

    public void peek() {
        if (!isEmpty()) {
            System.out.println("Front Element: " + queue[front]);
        } else {
            System.out.println("Queue is Empty!");
        }
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is Empty!");
        } else {
            System.out.print("Queue: ");
            for (int i = front; i <= rear; i++) {
                System.out.print(queue[i] + " ");
            }
            System.out.println();
        }
    }
}

public class QueueUsingArray {
    public static void main(String[] args) {
        ArrayQueue q = new ArrayQueue(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.display();

        q.peek();
        q.dequeue();
        q.display();

        q.dequeue();
        q.dequeue();
        q.dequeue();
    }
}