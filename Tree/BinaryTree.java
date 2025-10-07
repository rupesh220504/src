package Tree;

import java.util.Scanner;

public class BinaryTree {
    public BinaryTree(){

    }
    private static class Node{
        int value;
        Node left;
        Node right;

        public Node(int value){
            this.value = value;
        }
    }
    private Node root;

    //insert elements
    public void populate(Scanner scan){
        System.out.println("Enter the Root Node: ");
        int value = scan.nextInt();
        root = new Node(value);
        populate(scan,root);
    }

    public void populate(Scanner scan,Node node){
        System.out.println("Do tou want to enter left of "+node.value + " ? (true/false)");
        boolean left = scan.nextBoolean();
        if(left){
            System.out.println("Enter the value of the left of "+node.value);
            int value = scan.nextInt();
            node.left = new Node(value);
            populate(scan,node.left);
        }

        System.out.println("Do tou want to enter right of "+node.value + " ? (true/false)");
        boolean right = scan.nextBoolean();
        if(right){
            System.out.println("Enter the value of the right of "+node.value);
            int value = scan.nextInt();
            node.right = new Node(value);
            populate(scan,node.right);
        }
    }
    public void display(){
        display(root,"");
    }
    private void display(Node node, String indent){
        if(node != null){
            return;
        }
        System.out.println(indent + node.value);
        display(node.left , indent + "\t");
        display(node.right , indent + "\t");
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        BinaryTree tree = new BinaryTree();
        tree.populate(scan);
        tree.display();
    }


}
