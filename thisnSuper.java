public class thisnSuper {
    public static void main(String[] args) {
        SubMulti m=new SubMulti(215,"nani");
        m.pMethod();
        m.dis();
    }
    
}
class Multi{
    int i;
    String name;
    String gender;
    // public Multi(int i){
    //     this(i,"cse"); //this() for a constructor must be written first before any statements
    //     System.out.println("in the parent class");
    //     // this(i,"cse");
    // }
    public Multi(int i,String name,String gender){
        this.i=i;
        this.name=name;
        this.gender=gender;
        System.out.println("parameterized constructor in parent class");
    }
    public void pMethod(){
        System.out.println("in parent method "+i+"and branch is"+name+" gender is "+gender);
    }
    public void dis(){
        System.out.println("method of multi");
    }
}
class SubMulti extends Multi{
    String gender;
    public SubMulti(int i,String name){
        super(i, name,"male");
        System.out.println("in sub multi constructor");
    }
    public void dis(){
        super.dis(); //you can access the methods of parent class of same name using super 
        System.out.println("method of sub multi");
    }
}

