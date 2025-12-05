package text17;

public class text17 {
    public static void main(String[] args) {
        Buffer buffer = new Buffer(3); // 缓冲区容量为3
        Producer producer = new Producer(buffer);
        Consumer consumer = new Consumer(buffer);

        producer.start();
        consumer.start();
    }
}
