package Java.ADTs;
class TreeNode{
    int data;
    TreeNode left, right;
    public TreeNode(int data){
        this.data = data;
        left = right = null;
    }
}

class BST{
    TreeNode root;
   
    public BST(){
        root = null;
       
    }

    void insert(int value){
       root = insertRec(root, value);
    }

    TreeNode insertRec(TreeNode root, int value){
        if(root == null) {
          return new TreeNode(value);
        }
         
        if(value<root.data){
            root.left=insertRec(root.left, value);
        }
        else if(value>root.data){
            root.right=insertRec(root.right, value);
        }

        return root;
    }

    void inorder(){
       inorderRec(root);
       System.out.println();
    }

    void inorderRec(TreeNode root){
        if(root!=null){
          inorderRec(root.left);
          System.out.print(root.data + " ");
          inorderRec(root.right);
        } 
    }

    void preorder(){
       preorderRec(root);
       System.out.println();
    }

    void preorderRec(TreeNode root){
        if(root!=null){
          System.out.print(root.data + " ");
          preorderRec(root.left);
          preorderRec(root.right);
        } 
    }

    void postorder(){
       postorderRec(root);
       System.out.println();
    }

    void postorderRec(TreeNode root){
        if(root!=null){
          postorderRec(root.left);
          postorderRec(root.right);
          System.out.print(root.data + " ");
        } 
    }

}

 class tree{
    public static void main(String[] args){
        BST tree = new BST();

        tree.insert(400);
        tree.insert(500);
        tree.insert(200);
        tree.insert(600);
        tree.insert(100);
        tree.insert(300);
        System.out.print("Inorder: ");
        tree.inorder();
        System.out.print("Preorder: ");
        tree.preorder();
        System.out.print("Postorder: ");
        tree.postorder();
       
    }
}