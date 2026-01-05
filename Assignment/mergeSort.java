package Java.Assignment;

class Merge{
    Merge(){

    }

    void merging(int[] array){
        int length = array.length;
        if(length<=1){
            return;
        }

        int middle = length/2;
        int[] leftArray = new int[middle];
        int[] rightArray = new int[length-middle];

        int i= 0, j=0;//(i) keeps track of left array while (j) keeps track of right array

        for(;i<length; i++){
            if(i<middle){
                leftArray[i]=array[i];
            } else{
                rightArray[j]=array[i];
                j++;
            }
        }

        merging(leftArray);
        merging(rightArray);

        mergeHelper(leftArray, rightArray, array);
    }

    private void mergeHelper(int[] leftArray, int[] rightArray, int[] array){
        int leftSize = array.length/2;
        int rightSize = array.length - leftSize;
        int i=0, l=0, r=0; //i will keep track of the main array while l will keep track of the left sub array while r will keep track of the right sub array.

        while(l<leftSize && r<rightSize){

            if(leftArray[l]<rightArray[r]){
                array[i]=leftArray[l];
                i++;
                l++;
            } else{
                array[i]=rightArray[r];
                i++;
                r++;
            }
        }

        while(l<leftSize){
           array[i]=leftArray[l];
            i++;
            l++;
        }

         while(r<rightSize){
           array[i]=rightArray[r];
            i++;
            r++;
        }



    }


}

public class mergeSort{
    public static void main(String[] args){

        int[] array = {3, 5, 6, 7, 8, 9, 0, 2, 1};

        Merge sort = new Merge();

        sort.merging(array);
        
        System.out.print('[');
        for(int i=0; i<array.length; i++){
            System.out.print( + array[i] + ", ");
        }
        System.out.print(']');

    }
}