import java.util.Scanner;
public class Conditionals {
public static void main(String args[]){
    Scanner nosk= new Scanner(System.in);
    System.out.println("give a no.");
   
    int a=Integer.valueOf(nosk.nextLine());
     System.out.println("Give another one");
    int b=Integer.valueOf(nosk.nextLine());
 if(a>b){
    System.out.println(a+" is bigger");
 }
else{
    System.out.println(b+ " is bigger");
}}
    
}
