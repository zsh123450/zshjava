package text17;
import java.util.LinkedList;
import java.util.Queue;

class Buffer {
    private final Queue<Integer> queue; // 初始化后不再修改引用，声明为final
    private final int capacity; // 容量固定，声明为final

    public Buffer(int capacity) {
        this.capacity = capacity; // 仅在构造器中赋值一次
        this.queue = new LinkedList<>(); // 仅在构造器中初始化一次
    }

    // 生产/消费方法逻辑不变...
    public synchronized void produce(int product) throws InterruptedException {
        while (queue.size() == capacity) {
            System.out.println("缓冲区已满，生产者等待...");
            wait();
        }
        queue.add(product);
        System.out.println("生产者生产：" + product + "，当前缓冲区大小：" + queue.size());
        notify();
    }

    public synchronized int consume() throws InterruptedException {
        while (queue.isEmpty()) {
            System.out.println("缓冲区为空，消费者等待...");
            wait();
        }
        int product = queue.poll();
        System.out.println("消费者消费：" + product + "，当前缓冲区大小：" + queue.size());
        notify();
        return product;
    }
}