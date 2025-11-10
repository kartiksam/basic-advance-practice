package work;

public class Mainn

{

    public static void main(String[] args){
        System.out.println("hello");
//using java anonymous clases
        MyInter i=new MyInter() {
            @Override
            public void sayHello() {
System.out.println("hello two");
            }
        };
        i.sayHello();

        //using lambda expression
        MyInter i2=()->System.out.println("hello three");
        i2.sayHello();
    }
}
