package Java.Miti;

public class BinSearch {
    Mti root;

    void insert(Mti node){
       root=insertHelper(root, node);
    }

    private Mti insertHelper(Mti root, Mti node){
         if(root==null){
            root=node;
            return root;
        } 
        
        else if(node.data<root.data){
            root.left=insertHelper(root.left, node);
        } else {
            root.right=insertHelper(root.right, node);
        }

        return root;
    }


    void display(){

      displayHelper(root);

    }

    void displayHelper(Mti root){

        if(root!=null){
            displayHelper(root.left);
            System.out.println(root.data);
            displayHelper(root.right);
        }    

    }

    public boolean search(int data){

        return searchHelper(root, data);
    }

    private boolean searchHelper(Mti root, int data){
        if(root == null){
            return false;
        }
        else if(root.data == data){
            return true;
        }
        else if(root.data>data){
            return searchHelper(root.left, data);
        }
        else{
            return searchHelper(root.right, data);
        }
    }
}
