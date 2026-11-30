package javaAssignment30112026;

public class DeadLock {

    public static void main(String[] args) {

        final String resource1 = "Pen";
        final String resource2 = "Notebook";

     
        Thread t1 = new Thread(() -> {

            synchronized (resource1) {

                System.out.println("Thread 1 locked Pen");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                synchronized (resource2) {

                    System.out.println("Thread 1 locked Notebook");
                }
            }
        });


        Thread t2 = new Thread(() -> {

            synchronized (resource2) {

                System.out.println("Thread 2 locked Notebook");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                synchronized (resource1) {

                    System.out.println("Thread 2 locked Pen");
                }
      
            }
        });

        t1.start();
        t2.start();
    }
}


