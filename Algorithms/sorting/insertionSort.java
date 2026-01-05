package Java.Algorithms.sorting;

class Insert{
    int[] arr = {3,1,2,6,5,4,7};

    Insert(){
    }

    void display(){
        for(int i=0; i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }

    void sort(){
        for (int i=0; i<arr.length;i++){
            int key=arr[i];
            int j=i-1;

            while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }

            arr[j+1]=key;
        }
    }
}

public class insertionSort {
    public static void main(String[] args){
        Insert in = new Insert();
        System.out.println("\nBefore sorting");
        in.display();
        System.out.println("\nBefore sorting");
        in.sort();
        in.display();
    }
}
