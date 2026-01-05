package Java.ADTs;

 class MinHeapC {
    int[] heap;
    int size;
    int capacity;
//constructor
    MinHeapC(int capacity){
        this.capacity=capacity;
        heap = new int[capacity];
        size=0;
    }
//insert method
    void insert(int value){
        if(size==capacity){
            System.out.println("Heap full!");
            return;
        }

        heap[size]=value;
        int current=size;
        size++;
//bubble up
        while(current>0 && heap[current]<heap[parent(current)]){
            swap(current, parent(current));
            current=parent(current); 
        }

    }
//heapify
    void heapify(int index){
        int smallest = index;
        int left = leftChild(index);
        int right = rightChild(index);

        if(left<size && heap[left]<heap[smallest]){
            smallest=left;
        }
        if(right<size && heap[right]<heap[smallest]){
            smallest=right;
        }
        if(smallest!=index){
            swap(index, smallest);
            heapify(smallest);
            
        }

    }


    int parent(int i){
        return (i-1)/2;
    }
    int leftChild(int i){
        return 2*i+1;
    }
    int rightChild(int i){
        return 2*i+2;
    }

    void display(){
        for(int i=0; i<size; i++){
            System.out.print(heap[i] + " ");

        }
    }

    void swap(int i, int j){
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

}

public class minHeap{
    public static void main(String[] args){
        MinHeapC heap =  new MinHeapC(12);

        heap.insert(1234);
        heap.insert(23);
        heap.insert(5241);
        heap.insert(641);
        heap.insert(646);
        heap.insert(3451);
        heap.insert(64326);
        heap.insert(45125);
        heap.insert(41235);
        heap.insert(43266);
        heap.insert(6532);
        heap.insert(534545);
        heap.display();
    }
}
