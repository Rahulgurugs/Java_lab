class MyThread extends Thread {

    MyThread(String name) {
        super(name);
        start();
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " : " + i);
        }
    }
}

class ThreadDemo {
    public static void main(String[] args) {

        MyThread t = new MyThread("Child Thread");

        for (int i = 1; i <= 5; i++) {
            System.out.println("Main Thread : " + i);
        }
    }
}
