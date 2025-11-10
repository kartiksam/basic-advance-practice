package methref;

public class Stuff {

    public static void doStuff(){
        System.out.println("I am doing task ");

    }

    public static void threadTask(){

        for(int i=1;i<=10;i++){
            System.out.println(i*2);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
