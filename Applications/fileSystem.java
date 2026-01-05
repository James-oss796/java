package Java.Applications;
import java.util.ArrayList;
import java.util.List;

class FileNode{
    String name;
    boolean isFile;
    List<FileNode> children;

    FileNode(String name, boolean isFile){
        this.name=name;
        this.isFile=isFile;
        if(!isFile) children = new ArrayList<>();
    }

    void addChild(FileNode child){
        if(!isFile) children.add(child);
    }
}


public class fileSystem {

    static void printTree(FileNode node, String indent){
       System.out.println(indent + (node.isFile ? "|file:" : "|folder:" ) + node.name);

       if(!node.isFile){
        for(FileNode child : node.children){
            printTree(child, indent + " ");
        }
       }
    }
    public static void main(String[] args){
         FileNode root = new FileNode("Documents", false);
         FileNode photos = new FileNode("Photos", false);
         FileNode music = new FileNode("Music", false);

         root.addChild(photos);
         root.addChild(music);

         photos.addChild(new FileNode("Christmas.png", true));
         photos.addChild(new FileNode("NewYear.jpg", true));

         music.addChild(new FileNode("Utukufu.mp3", true));
         music.addChild(new FileNode("Kidolejuu.mp3", true));

         printTree(root, "");

    }
}
