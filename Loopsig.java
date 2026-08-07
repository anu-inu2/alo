import java.util.Scanner;

public class Loopsig{
    public static void main(String args[]){
    Scanner nosk = new Scanner(System.in);
    System.out.println("where should we start?");
    int a = Integer.valueOf(nosk.nextLine());
    int target= a+5;
    while(true){
    System.out.println(a);
    if(a>=target){
        break;
    }
    a=a+1;}
    
    
}
}