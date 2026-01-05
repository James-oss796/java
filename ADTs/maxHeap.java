package Java.ADTs;

class Task {
    String id;
    String name;
    int priority; // higher value -> higher priority
    int duration; // simulated processing time (units)
    int arrival; // arrival time (units)

    Task(String id, String name, int priority, int duration, int arrival){
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.duration = duration;
        this.arrival = arrival;
    }

    public String toString(){
        return id + ":" + name + "(p=" + priority + ",d=" + duration + ",a=" + arrival + ")";
    }
}

// Max-heap of Task objects ordered by Task.priority
class MaxHeapC {
    Task[] heap;
    int size;
    int capacity;

    MaxHeapC(int capacity){
        this.capacity = capacity;
        heap = new Task[capacity];
        size = 0;
    }

    void insert(Task t){
        if(size == capacity){
            System.out.println("Heap full! cannot insert " + t);
            return;
        }
        heap[size] = t;
        int current = size;
        size++;
        while(current > 0 && heap[current].priority > heap[parent(current)].priority){
            swap(current, parent(current));
            current = parent(current);
        }
    }

    boolean isEmpty(){
        return size == 0;
    }

    Task extractMax(){
        if(size == 0) return null;
        Task root = heap[0];
        heap[0] = heap[size - 1];
        heap[size - 1] = null;
        size--;
        if(size > 0) heapify(0);
        return root;
    }

    void heapify(int index){
        int largest = index;
        int left = leftChild(index);
        int right = rightChild(index);

        if(left < size && heap[left].priority > heap[largest].priority){
            largest = left;
        }
        if(right < size && heap[right].priority > heap[largest].priority){
            largest = right;
        }
        if(largest != index){
            swap(index, largest);
            heapify(largest);
        }
    }

    int parent(int i){
        return (i - 1) / 2;
    }

    int leftChild(int i){
        return 2 * i + 1;
    }

    int rightChild(int i){
        return 2 * i + 2;
    }

    void display(){
        for(int i = 0; i < size; i++){
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }

    void swap(int i, int j){
        Task temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

}

public class maxHeap{
    // Demo: simple Task Scheduler that always executes highest-priority available task
    public static void main(String[] args){
        MaxHeapC heap = new MaxHeapC(32);

        // Sample tasks (id, name, priority, duration, arrival)
        Task[] tasks = new Task[]{
            new Task("T1", "Check-in", 2, 3, 0),
            new Task("T2", "Critical fix", 10, 5, 0),
            new Task("T3", "Report", 4, 2, 0),
            new Task("T4", "Email", 1, 1, 0),
            new Task("T5", "Deploy", 8, 4, 0),
            new Task("T6", "Backup", 3, 6, 0)
        };

        // Insert all tasks (in a real app, tasks could arrive dynamically)
        for(Task t : tasks) heap.insert(t);

        System.out.println("Scheduling tasks by priority (higher first):");
        int currentTime = 0;
        int totalWait = 0;
        int count = 0;

        while(!heap.isEmpty()){
            Task t = heap.extractMax();
            if(t == null) break;
            int wait = currentTime - t.arrival;
            if(wait < 0) wait = 0;
            totalWait += wait;
            System.out.printf("Start=%3d | %s | priority=%2d | wait=%2d | duration=%2d\n",
                currentTime, t.toString(), t.priority, wait, t.duration);
            currentTime += t.duration;
            count++;
        }

        double avgWait = count == 0 ? 0 : (double) totalWait / count;
        System.out.println();
        System.out.printf("Total tasks=%d, Total time=%d, Avg wait=%.2f\n", count, currentTime, avgWait);
    }
}
