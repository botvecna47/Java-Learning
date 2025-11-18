public class ConcurrencyBasicsDemo {
    static class Worker implements Runnable {
        private final int id;
        Worker(int id){ this.id = id; }
        public void run(){
            for (int i = 0; i < 3; i++) {
                System.out.println("worker " + id + " step " + i);
            }
        }
    }
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(new Worker(1));
        Thread t2 = new Thread(new Worker(2));
        t1.start(); t2.start();
        t1.join(); t2.join();
        System.out.println("done");
    }
}
