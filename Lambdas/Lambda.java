package Java.Lambdas;

public class Lambda {
    public static void main(String[] args){

        Printable lambdaPrint= (p, s) -> "meowing" + s;
   
        printThing(lambdaPrint);
    }

    static void printThing(Printable thing){
        thing.print("its", "ing");
    }
}
