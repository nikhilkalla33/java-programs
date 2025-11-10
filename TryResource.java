import java.io.BufferedReader;
//import java.io.IOException;
import java.io.InputStreamReader;
//import java.util.Scanner;

public class TryResource {
    public static void main(String[] args) {
        //try resource is used mainly for closing the resources,connnections 
        // int num;
        // System.out.println("enter a nnumber :");
        // try(Scanner sc = new Scanner(System.in)){
        //     num  = sc.nextInt();
        // }
        //   System.out.println("number is "+num);  we cannot use two streams for reading values 
        //from resource while it was closed in the first try-resource
          System.out.println("enter another number: ");
          try(BufferedReader br= new BufferedReader(new InputStreamReader(System.in))){
                int num1=Integer.parseInt(br.readLine());
                System.out.println("number is "+num1);
          }
          catch(NumberFormatException n){
            System.out.println("not an integer,enter again ");
          }
          catch(Exception e){
            System.out.println("something went wrong"+e);
          }
    }
}
