class Myrunnable implements Runnable{
    public void run(){
        try{
            System.out.println(Thread.currentThread().getName()+"is Running");
            Thread.sleep(500);

        }
        catch(InterruptedException e)
        {
            e.printStackTrace();
        }
        System.out.println(Thread.currentThread().getName()+"is Finished");
    }
}

class Runnableexample{
    public static void main(String[] args){
        Myrunnable m1 = new Myrunnable();
        Myrunnable m2 = new Myrunnable();

        Thread t1 = new Thread(m1,"Thread-1");
        Thread t2 = new Thread(m2 , "Thread -2");

        t1.start();
        t2.start();
    }
}