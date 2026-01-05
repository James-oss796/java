package Java.Applications;

import java.util.Scanner;

class DecisionNode{
    String QueOrAns;
    DecisionNode YesChild, NoChild;

    DecisionNode(String QueOrAns){
        this.QueOrAns=QueOrAns;
    }
}

public class decisionChatBot {

    static void traverseTree(DecisionNode node){
        Scanner sc=new Scanner(System.in);

        if(node.YesChild == null && node.NoChild == null){
            System.out.println("Answer: " + node.QueOrAns);
            sc.close();
            return;
        }

        System.out.println(node.QueOrAns + "(yes/no)");
        String response = sc.nextLine().trim().toLowerCase();

        if(response.equals("yes") && node.YesChild != null){
            traverseTree(node.YesChild);
        } else if(response.equals("no") && node.YesChild != null){
            traverseTree(node.NoChild);
        } else{
            System.out.println("Invalid response. Try again.");
            traverseTree(node);
        }

        sc.close();
    }
    public static void main (String[] args){
            DecisionNode root = new DecisionNode("Are You Hungry?");
            root.YesChild = new DecisionNode("Eat a sandwich!");
            root.NoChild = new DecisionNode("Have you done homework?");
            root.NoChild.NoChild =new DecisionNode("Do your homework now.");
            root.NoChild.YesChild = new DecisionNode("Relax and Watch TV.");

            traverseTree(root);
    }
}
