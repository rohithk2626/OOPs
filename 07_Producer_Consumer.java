// Experiment 7: Producer-consumer using inter-thread communication
class Buffer {
    private int item;
    private boolean available = false;

    synchronized void produce(int value) throws InterruptedException {
        while (available)
            wait();

        item = value;
        System.out.println("Produced: " + item);
        available = true;
        notifyAll();
    }

    synchronized int consume() throws InterruptedException {
        while (!available)
            wait();

        int value = item;
        System.out.println("Consumed: " + value);
        available = false;
        notifyAll();
        return value;
    }
}

class Producer extends Thread {
    private final Buffer buffer;

    Producer(Buffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        try {
            for (int i = 1; i <= 5; i++)
                buffer.produce(i);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class Consumer extends Thread {
    private final Buffer buffer;

    Consumer(Buffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        try {
            for (int i = 1; i <= 5; i++)
                buffer.consume();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class ProducerConsumer {
    public static void main(String[] args) {
        Buffer buffer = new Buffer();
        Producer p = new Producer(buffer);
        Consumer c = new Consumer(buffer);

        p.start();
        c.start();
    }
}
