class ThreadOne extends Thread {
    public void run() {
        System.out.println("Thread One running");
    }
}

class ThreadTwo extends Thread {
    public void run() {
        System.out.println("Thread Two running");
    }

    public static void main(String[] args) {
        ThreadOne t1 = new ThreadOne();
        ThreadTwo t2 = new ThreadTwo();

        t1.start();
        t2.start();
    }
}