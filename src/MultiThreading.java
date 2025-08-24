import java.lang.Thread;

class First extends Thread{

    public void run(){
        try{
        for(int i=0;i<11;i++){
            System.out.println(i);
//            Thread.sleep(500);
        }
        }
        catch (Exception e){
            System.out.println("Exception occured:"+e);
        }
    }

}
class Second extends Thread{

    public void run(){
        try{
        for(int i=11;i<21;i++){
            System.out.println(i);
//            Thread.sleep(1000);
        }
        }
        catch (Exception e){
            System.out.println("Exception occured:"+e);
        }
    }

}

public class MultiThreading {
    public static void main(String[] args){
        First f = new First();
        Second s = new Second();
        f.setPriority(Thread.MIN_PRIORITY);
        s.setPriority(Thread.MAX_PRIORITY);
        f.start();
        s.start();

    }
}
