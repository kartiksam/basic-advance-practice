package futurAndCompetableFuture;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class FutureDemo {

    public static void main(String[] args){


        Future<Object> futureObject= Executors.newSingleThreadExecutor().submit(()->{
            TimeUnit.SECONDS.sleep(2);
            return "Hello world";
                }
        );


        while (!futureObject.isDone()){
            System.out.println("still waiting");
        }

        try {
            System.out.println("Result -> " + futureObject.get());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }


    }
}
