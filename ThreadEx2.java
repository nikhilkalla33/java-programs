public class ThreadEx2 {
    public static void main(String[] args) {
        Onet obj1=new Onet();
//the runnable interface is a functional interface which has run()
//since it don't have the start()which is a thread object, we have to create a thread object
// in which wee pass the object of runnable interface class
        Thread t1=new Thread(obj1);
        t1.start();
//wee can also hold the object of a class using the interface which is being implemented
        // Twot obj2 =new Twot(); or
        Runnable obj2=new Twot();
        Thread t2=new Thread(obj2);
        t2.start();
    }
}
class Onet implements Runnable{
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("hiii");
        }
    }
}
class Twot implements Runnable{
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("hello ");
        }
    }
}

