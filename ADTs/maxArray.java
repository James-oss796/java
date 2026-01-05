package Java.ADTs;

public class maxArray {
     static class ArrayList{
        int[] arr;
        int size;

        ArrayList(int capacity){
            arr= new int[capacity];
            this.size=0;
        }

        void insert(int value){
            if(size==arr.length){
                System.out.println("Array index out of bounds sir!");
                return;
            }

            arr[size]=value;
            size++;
        }

        int linearSearch(int index){
            
            for(int i=0; i<arr.length;i++){
                if(arr[index]==arr[i]){
                   return arr[i];
                }
            }
            return -1;
        }


        void searchMax(){
            int max = 0;
            for(int i=0; i<arr.length;i++){
               arr[i]=max;
               for(int j=1; j<=arr.length-1; j++){
                   if(max<arr[j]){
                   max=arr[j];
                }
               }
            }
            System.out.println(max + " is the maximum element in the array.");

        }

        void display(){
            for(int i=0; i<size; i++){
                System.out.print(arr[i] + " ");

            }
            System.out.println();
        }
    }

    public static void main(String[] args){
        ArrayList array = new ArrayList(214);

       for(int i=0; i<214; i++){
        array.insert(i);
       }
        array.display();
        array.searchMax();

        System.out.println(array.linearSearch(4));
        
        
        
    }
}
