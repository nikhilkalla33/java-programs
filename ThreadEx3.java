public class ThreadEx3 {
    public static void main(String[] args) {
        //threads using lambda expressions
        Runnable obj1=() -> {
            for(int i=0;i<5;i++){
                System.out.println("hey");
            }
        };
        Runnable obj2=() -> {
            for(int i=0;i<5;i++){
                System.out.println("hii");
            }
        };
        Thread t1=new Thread(obj1);
        Thread t2=new Thread(obj2);
        try{
        Thread.sleep(2);
        }
        catch(Exception e){
            System.out.println(e);
        }
        t1.start();
        t2.start();
    }
}
