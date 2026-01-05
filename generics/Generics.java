package Java.generics;

import java.util.ArrayList;
import java.util.List;

public class Generics {
    public static void main(String[] args){
        
    List<Cat> catList=new ArrayList<>();
    catList.add(new Cat());
    printList(catList);

    }

    private static void printList(List<? extends Animal> myList){
        System.out.println();

    }
}
