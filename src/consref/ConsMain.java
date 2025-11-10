package consref;

public class ConsMain
{
public static void main(String[] args){

    System.out.println("learning constructor refrence");

//    impl of provider refrence
    Provider provider=()->{
        return new Student();
    };
    Student s=provider.getStudent();
    s.display();

//using cons refrence
    Provider provider1=Student::new;
    Student s1=provider1.getStudent();
    s1.display();


}



}
