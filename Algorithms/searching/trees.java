package Java.Algorithms.searching;

public class trees {
    public static void main(String[] args){
        Bst search = new Bst();

        search.insert(new Node(5));
        search.insert(new Node(6));
        search.insert(new Node(9));
        search.insert(new Node(1));
        search.insert(new Node(0));
        search.insert(new Node(3));
        search.insert(new Node(2));
        search.insert(new Node(4));
        search.insert(new Node(8));

       
        search.display();
        
    }
}
