package Java.exceptions;

public class tryCatch {
    public static void main(String[] args){
        try{
            int x = 10 / 0;
            System.out.println(x);
        } catch(ArithmeticException e){
            System.out.println("You divided by zero");
           
        } 
    }
}
