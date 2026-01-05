package Java.Assignment;

class Insert{
    Insert(){}

    void sort(int[] array){

        for(int i=0; i< array.length; i++){
            int key=array[i];
            int j=i-1;

            while(j>=0 && array[j]>key){
                array[j+1]=array[j];
                j--;
            }

            array[j+1]=key;


        }

    }
}

public class insertion {
    public static void main(String[] args){

        int[] array = {4, 3, 5, 2, 1, 6, 7, 8, 9, 0};

        Insert sort = new Insert();

        sort.sort(array);

        for(int i=0; i<array.length; i++){
            System.out.print(array[i] + " ");
        }



    }
    
}
