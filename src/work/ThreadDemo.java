package work;

public class ThreadDemo {
    public static void main(String[] args) {

        Runnable thread1 = () -> {
            for (int i = 0; i <= 10; i++) {
                System.out.println(i);
                try {
                    Thread.sleep(1000);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        };
        Thread t = new Thread(thread1);
        t.setName("kartik");
        t.start();
    }
}