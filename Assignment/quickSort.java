package Java.Assignment;
class Quick{
    Quick(){}
    void quickS(int[] arr, int start, int end){
        if(end<=start){
            return;
        }
        int pivot= quickHelper(arr, start, end);
        quickS(arr, start, pivot-1);
        quickS(arr, pivot+1, end);
    }
    int quickHelper(int[] arr, int start, int end){
        int pivot = arr[end];
        int i=start-1;
        for(int j=start; j<=end-1; j++){
            if(arr[j]<pivot){
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            } 
        }
        i++;
        int temp = arr[i];
        arr[i]=arr[end];
        arr[end] = temp;
        return i;
    }
}
public class quickSort {
    public static void main(String[] args){
        int[] arr={9, 6, 4, 5, 3, 2, 1, 7, 0, 8};
        Quick sort = new Quick();
        sort.quickS(arr, 0, arr.length-1);
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
