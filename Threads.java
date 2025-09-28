class A implements Runnable{

    public void run(){
        for(int i=0;i<=50;i++){
            System.out.println("Hi");
        }
    }
}

class B implements Runnable{

    public void run(){
        for(int i=0;i<=50;i++){
            System.out.println("Hello");
        }
    }
}



public class Threads {

    public static void main(String[] args){

        A objA=new A();
        B objB=new B();

        Thread t1=new Thread(objA);
        Thread t2=new Thread(objB);

        t1.start();
        t2.start();

//        to wait for te two to finish then continue

        try {t1.join();
            t2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Bye");

    }
}
