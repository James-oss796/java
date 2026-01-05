package Java.Algorithms.sorting;

class Merging{
  Merging(){}

  public void mergeS(int[] array){
        int length=array.length;
        if(length<=1) return;

        int middle=length/2;
        int[] leftArray=new int[middle];
        int[] rightArray=new int[length-middle];
        int i=0;
        int j=0;

        for(;i<length;i++){
          if(i<middle){
            leftArray[i]=array[i];
          } else{
            rightArray[j]=array[i];
            j++;
          }
        }

        mergeS(leftArray);
        mergeS(rightArray);

        merge(leftArray, rightArray, array);
  }

  private void merge(int[] leftArray, int[] rightArray, int[] array){
    int leftSize=array.length/2;
    int rightSize=array.length-leftSize;
    int i=0, l=0, r=0;

    while(l<leftSize && r<rightSize){
      if(leftArray[l]<rightArray[r]){
        array[i++]=leftArray[l++];
      }else{
        array[i++]=rightArray[r++];
      }
    }

    while(l<leftSize){
      array[i++]=leftArray[l++];
    }

    while(r<rightSize){
      array[i++]=rightArray[r++];
    }
  }
}

public class mergeSort{
  public static void main(String[] args){
    int[] array={4, 5, 6, 1, 2, 9, 0};
     Merging merge = new Merging();
     merge.mergeS(array);

    for(int i=0; i<array.length;i++){
      System.out.print(array[i] + " ");
    }
  }
}