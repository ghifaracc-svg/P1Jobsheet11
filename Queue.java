public class Queue {
    int[] data;
    int front, rear, size, max;

    public Queue(int n) {
        max = n;
        data = new int[max];
        size = 0;
        front = rear = -1;
    }

    boolean isEmpty() {
        return size == 0;
    }

    boolean isFull() {
        return size == max;
    }

    void peek() {
        if (!isEmpty()) {
            System.out.println("Front data: " + data[front]);
        } else {
            System.out.println("Queue Underflow!!!");
            System.exit(0);
        }
    }

    void print() {
        if (!isEmpty()) {
            int i = front;

            while (i != rear) {
                System.out.print(data[i] + " ");
                i = (i + 1) % max;
            }

            System.out.println(data[i] + " ");
            System.out.println("Number of element: " + size);

        } else {
            System.out.println("Queue Underflow!!!");
            System.exit(0);
        }
    }

    void clear() {
        if (!isEmpty()) {
            front = rear = -1;
            size = 0;
            System.out.println("All data has been successfully removed!");
        } else {
            System.out.println("Queue Underflow!!!");
            System.exit(0);
        }
    }

    void enqueue(int dt) {

        if (!isFull()) {

            if (isEmpty()) {
                front = rear = 0;
            } else {
                rear = (rear + 1) % max;
            }

            data[rear] = dt;
            size++;

            System.out.printf("%d is successfully added at index %d\n", dt, rear);

        } else {
            System.out.println("Queue Overflow!!!");
            System.exit(0);
        }
    }

    int dequeue() {

        int dt = 0;

        if (!isEmpty()) {

            dt = data[front];
            size--;

            if (isEmpty()) {
                front = rear = -1;
            } else {
                front = (front + 1) % max;
            }

        } else {
            System.out.println("Queue Underflow!!!");
            System.exit(0);
        }

        return dt;
    }
}