package Java.Algorithms.sorting;

class Comb{
    Comb(){}

    void sort(int[] array){
        int n = array.length;
        int gap = n;
        boolean swapped = true;
        double shrink = 1.3;

        while(gap>1 || swapped){
            gap=(int) (gap/shrink);
            if(gap<1){
                gap=1;
            }
            swapped = false;
        }

        for(int i = 0; i+gap<n; i++){
            if(array[i]>array[i+gap]){
                int temp = array[i];
                array[i] = array[i+gap];
                array[i+gap] = temp;
                swapped = true;

            }
        }

    }
}

public class combSort {
    public static void main(String[] args){
        int[] array = {5,3,2,1,6,7,8,9,0,4};

        Comb sort = new Comb();

        sort.sort(array);

        for(int i=0; i<array.length; i++){
            System.out.print(array[i] + " ");
        }

        System.out.println(array);

    }
}
