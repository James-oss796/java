package Java.ADTs;

class StackNode{
    int capacity;
    int top;
    int[] stack;

    StackNode(int capacity){
        stack=new int[capacity];
        this.top=-1;
        this.capacity=capacity;
    }

    void push(int data){
        if(!isFull()){
            top++;
            stack[top]=data;
        } else{
            System.out.println("Stack Overflow");
        }
    }

    void pop(){
        if(!isEmpty()){
            top--;
        } else{
            System.out.println("Stack Underflow");
        }
    }

    void peek(){
        if(!isEmpty()){
            System.out.println(stack[top]);
        } else{
            System.out.println("Stack is empty");
        }
    }

    void display(){
        if(!isEmpty()){
            for(int i=top; i>=0; i--){
                System.out.println(stack[i]);
            }
        } else{
            System.out.println("Stack is empty");
        }
    }

    boolean isFull(){
        return top==capacity-1;
    }
    boolean isEmpty(){
        return top==-1;
    }
}
public class stacks {
    public static void main(String[] args) {
        StackNode stack=new StackNode(5);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.pop();
        stack.display();
    }
}
