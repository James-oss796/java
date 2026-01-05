package Java.Algorithms.sorting;

class Bubble{
    int[] arr ={2, 1, 9, 4, 0, 6, 8, 3, 5};
        
    Bubble(){
    }

    void sort(){
      for(int i=0;i<arr.length;i++){
          for(int j=0;j<arr.length-1-i;j++){
            if(arr[j]>arr[j+1]){
                int temp=arr[j+1];
                arr[j+1]=arr[j];
                arr[j]=temp;
            }
          }
      }
    }
    
    void display(){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }



}


public class bubbleSort {


    public static void main(String[] args){
      Bubble bub = new Bubble();
      System.out.println("\nBefore sorting.");
      bub.display();
      System.out.println("\nAfter sorting.");
      bub.sort();
      bub.display();

    }
}
