package Java.Algorithms.sorting;

class Quick{
    Quick(){}

    void qSort(int[] arr, int start, int end){
        if(end<=start){
            return;
        }

        int pivot= partition(arr, start, end);
        qSort(arr, start, pivot-1);
        qSort(arr, pivot+1, end);
    }

    int partition(int[] arr, int start, int end){

        int i=start-1;
        int pivot= arr[end];

        for(int j=start; j<=end-1; j++){
            if(arr[j]<pivot){
                i++;
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
         i++;
        int temp=arr[i];
        arr[i]=arr[end];
        arr[end]=temp;
        return i;

    }
}

public class quickSort{
    public static void main(String[] args){
        int[] arr={4,3,1,5,1,6,7};

        Quick sort=new Quick();

        sort.qSort(arr, 0, arr.length-1);

        for(int i=0; i<arr.length; i++){

            System.out.print(arr[i] + " ");
        }




    }
}