package Java.Applications;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
//tries
class TrieNode{
    TrieNode[] children = new TrieNode[26];
    boolean isEndOfWord = false;
}

class Trie{
    TrieNode root;

    public Trie(){
        root = new TrieNode();
    }

    void insert(String word){
        TrieNode node = root;
        for(char c: word.toLowerCase().toCharArray()){
            int index = c -'a';
            if(node.children[index]==null){
                node.children[index] = new TrieNode();
            }
            node=node.children[index];
        }
        node.isEndOfWord = true;
    }

    void search(String prefix){
        TrieNode node = root;
        for(char c: prefix.toLowerCase().toCharArray()){
            int index = c -'a';
            if(node.children[index]==null){
                System.out.println("No results found for: " + prefix);
                return;
            }
            node=node.children[index];
        }
        List<String> results = new ArrayList<>();
        dfs(node, prefix, results);
        System.out.println("Search results: "+ results);
    }

    private void dfs(TrieNode node, String word, List<String> results){
        if(node.isEndOfWord)results.add(word);
        for(char c='a'; c<='z'; c++){
            int index = c -'a';
            if(node.children[index]==null){
               dfs(node.children[index], word + c, results);
            }
    }
    }
}

//Decision tree for recommendations
class DecisionNode{
    String QueOrCon;
    DecisionNode yesChild;
    DecisionNode noChild;

    DecisionNode(String QueOrCon){
        this.QueOrCon=QueOrCon;
    }
}

class RecommendationTree{
    DecisionNode root;

    void traverse(){
        Scanner sc = new Scanner(System.in);
        DecisionNode current =root;
        while(current !=null){
            if(current.yesChild==null && current.noChild == null){
                System.out.println("We recommend:" + current.QueOrCon);
                break;
            }
            System.out.println(current.QueOrCon + "(yes/no)");
            String input = sc.nextLine().trim().toLowerCase();
            if(input.equals("yes")) current = current.yesChild;
            else if(input.equals("no")) current = current.noChild;
            else{
                 System.out.println("Please type yes or no");
                 
            }
            sc.close();
        }
    }
}

public class smartRecommend {
    public static void main(String[] args){
        Trie trie = new Trie();
        trie.insert("java tutorial");
        trie.insert("javascript basics");
        trie.insert("dance moves");
        trie.insert("data structures");
        trie.insert("deep learning");
       

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter search keyword:");
        String keyword = sc.nextLine();
        trie.search(keyword);

        RecommendationTree recTree = new RecommendationTree();
        recTree.root = new DecisionNode("Do you like programming?");
        recTree.root.yesChild= new DecisionNode("Try learning Java!");
        recTree.root.noChild= new DecisionNode("Do you like dancing?");
        recTree.root.noChild.yesChild= new DecisionNode("Check out dance tutorials");
        recTree.root.noChild.noChild= new DecisionNode("Explore other hobbies");
        recTree.traverse();

        sc.close();
    }
}
