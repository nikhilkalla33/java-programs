class One extends Thread{
        public void run(){
            for(int i=0;i<50;i++){
                System.out.println("hii");
                try
                { Thread.sleep(5);
                }
                catch(Exception e){
                    System.out.println(e);
                }   
            }
        }
}
class Two extends Thread{
    public void run(){
        for(int j=0;j<50;j++){
            System.out.println("hello");
        }
    }
}
//thread uses extends keyword if the class extending thread also want to inherit a class then it will not possible 
//since java does not allows multiple inheritance,hence we use runnable interface
public class ThreadEx1 {
    public static void main(String[] args){
        One obj1=new One();
        Two obj2=new Two();
        System.out.println(obj1.getPriority());
        // obj2.setPriority(Thread.MAX_PRIORITY);
        obj1.start();
        try{
            Thread.sleep(5);
        }
        catch(Exception e){
            System.out.println(e);
        }
        obj2.start();
        
    }
}
