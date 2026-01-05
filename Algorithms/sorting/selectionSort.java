package Java.Algorithms.sorting;

class Selection{
    int[] arr={6,1,0,3,7,5,4,2};

    Selection(){
    }

    void display(){
        for(int i=0; i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }

    void sort(){
        int n=arr.length;

        for(int i=0; i<n-1; i++){
            int minIndex=i;//select min index
            for(int j=i+1; j<n;j++){
                if(arr[j]<arr[minIndex]){
                    minIndex=j;
                }
            }

            int temp=arr[minIndex];
            arr[minIndex]=arr[i];
            arr[i]=temp;
        }
    }


}

public class selectionSort {
  public static void main(String[] args){
      Selection sele=new Selection();

      System.out.println("\nBefore sort");
      sele.display();
      System.out.println("\nAfter sort");
      sele.sort();
      sele.display();
  }
}
