package Java.ADTs;

import java.util.*;

public class hashTable {
    public static void main(String[] args){
        Hashtable<Integer, String> table=new Hashtable<>(89, 0.5f);

        table.put(100, "SpongeBob");
        table.put(193, "Squidward");
        table.put(200, "Patrick");
        table.put(150, "Sandy");
        table.put(107, "Gary");

        //table.remove(100);

        for(Integer key : table.keySet()){
            System.out.println(key.hashCode() % 89 + "\t" + key  + "\t" + table.get(key));

        }

        
    }
    
}
