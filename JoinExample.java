class JoinExample extends Thread {
    public void run() {
        System.out.println("Thread running");
    }

    public static void main(String[] args) throws InterruptedException {
        JoinExample t1 = new JoinExample();
        JoinExample t2 = new JoinExample();

        t1.start();
        t1.join();   // t1 finish aana apram t2 start

        t2.start();
    }
}