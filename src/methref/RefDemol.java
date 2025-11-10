package methref;

import java.time.format.DecimalStyle;

public class RefDemol {
    public static void main(String[] args){

        System.out.println("learminmg method refremce ");

//        Impl of workInter-- 1 way using method ref
//arguement must be same return tyee can be differnt
//         WorkInter workInter =Stuff::doStuff;
//        workInter.doTask();

//2nd way -using anonymous class4

//        WorkInter workInter=new WorkInter() {
//            @Override
//            public void doTask() {
//                System.out.println("hello");
//            }
//        };
//        workInter.doTask();


        //3rd way-using lambda expression

//        WorkInter workInter1=()->{
//            System.out.println("hello world");
//        };
//        workInter1.doTask();

        Runnable t1= Stuff::threadTask;
        Thread d=new Thread(t1);
        d.start();



    }
}
