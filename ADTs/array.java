package Java.ADTs;

class ArrayList{
    int[] arr;
    int size;

    ArrayList(int capacity){
        arr = new int[capacity];
        this.size=0;
    }

    void insert(int data){
        if(!(size==arr.length)){
            arr[size]=data;
            size++;
        } else{
            System.out.println("Array is full!");
            return;
        }
    }

    void deleteAt(int index){
        if(index<0 || index>=size){
            System.out.println("Index out of bounds!");
            return;
        }

        for(int i=index; i<size-1;i++){
            arr[i]=arr[i+1];
        }
        size--;

    }
        

    void display(){
        if(size==0){
            System.out.println("Array is empty!");
        }
        for(int i=0; i<size; i++){
           System.out.print(arr[i] + " ");
        }
    }
}

public class array {
    public static void main(String[] args) {
       ArrayList array = new ArrayList(6);
       array.insert(9);
       array.insert(8);
       array.insert(7);
       array.insert(4);
       array.insert(5);
       array.insert(6);
       array.display();
       System.out.println();
       array.deleteAt(4);
       array.display();
    }
}
