public class text12 {
    static class NumberTask implements Runnable {
        @Override
        public void run() {
            for (int i = 1; i <= 10; i++) {
                System.out.println("数字线程：" + i);
                // 休眠500ms，让输出更清晰（非必须）
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // 字母线程任务：输出A到J
    static class LetterTask implements Runnable {
        @Override
        public void run() {
            for (char c = 'A'; c <= 'J'; c++) {
                System.out.println("字母线程：" + c);
                // 休眠500ms，让输出更清晰（非必须）
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {
        // 创建线程任务
        Runnable numberTask = new NumberTask();
        Runnable letterTask = new LetterTask();

        // 创建线程并启动
        Thread numberThread = new Thread(numberTask);
        Thread letterThread = new Thread(letterTask);

        numberThread.start();
        letterThread.start();
    }
}
