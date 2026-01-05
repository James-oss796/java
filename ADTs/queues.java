package Java.ADTs;

class Queue{
    int[] queue;
    int capacity;
    int size;
    Queue(int capacity){
        queue=new int[capacity];
        this.capacity=capacity;
        this.size=0;
    }

    void insert(int value){
        if(!isFull()){
            queue[size]=value;
            size++;
        } else{
            System.out.println("Queue is full!");
        }
    }


    void display(){
        for(int i=0; i<size; i++){
            System.out.print(queue[i] + " ");
        }
        System.out.println();
    }


    boolean isFull(){
        return size==capacity;
    }
    boolean isEmpty(){
        return size==0;
    }
}

public class queues {
    public static void main(String[] args){
        Queue qu= new Queue(4);
        qu.isEmpty();
        qu.isFull();
        qu.insert(7);
        qu.insert(6);
        qu.insert(4);
        qu.display();
        

    }
}
