public class typeCast{   
     public static void main(String[] args) {
        Animal an=new Dog();
        Dog d=(Dog)an;
        d.bark();
        d.eat();
        d.sleep();

    }
}
 class Animal{
    public void eat()
    {
        System.out.println("eating ");
    }
    public void sleep(){
        System.out.println("sleeping ");
    }
}
 class Dog extends Animal{
    public void bark(){
        System.out.println("barkng ");
    }
}
    

