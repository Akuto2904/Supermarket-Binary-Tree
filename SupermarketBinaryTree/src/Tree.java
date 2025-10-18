import java.util.LinkedList;
import java.util.Queue;

public class Tree {

    Node root;

    //Constructor to create empty tree
    public Tree() {
        root = null;
    }

    /**
    * Inserts a new node into the tree
    * @param cost The cost of the item
    * @param name The name of the item
    * @param itemID The unique ID of the item
    */
    public void insert(double cost, String name, int itemID) {

        //Creating a new node
        Node newNode = new Node(cost, name, itemID);

        // If the tree is empty, make the new node the root
        if (root == null) {
            root = newNode;
        } else {
            //Initialising data storage nodes
            Node current = root;
            Node previous = null;

            //Finding where to insert node
            while (current != null) {
                previous = current;

                //Checking if shoud move left of, and if so performing operation
                if (newNode.itemID < current.itemID) {
                    current = current.left;

                } else if (newNode.itemID > current.itemID) { //Checking if shoud move right, and if so performing operation
                    current = current.right;

                } else { //Telling user item is already in tree
                    System.out.println("An item with that ID is already present within the database, please add another item.");
                    return;
                }
            }
            //Adding the node if unfound
            if (newNode.itemID < previous.itemID) {
                previous.left = newNode;
                System.out.println("Item added successfully!");
            } else {
                previous.right = newNode;
                System.out.println("Item added successfully!");
            }
        }

    }

    /**
    * Displays the tree in ascending order (smallest to largest itemID)
    * @param root The root node of the tree (or subtree)
    */
    public void displayTree(Node root){

        if(root!=null){
            displayTree(root.left); //move left
            System.out.println("Item ID: " + root.itemID + ", Name: " + root.name + ", Cost: " + root.cost);
            displayTree(root.right); //move right
        }

     }

    /**
     * Calculates the total cost of all items in the tree
     * @param root The root node
     * @return The total cost of all items
     */
    public double totalCost(Node root) {

        if (root == null) {
            return 0;
        }

        //Calculating the cost of each subtree using recursion

        double leftTotal = totalCost(root.left);

        double currentCost = root.cost;

        double rightTotal = totalCost(root.right);

        return leftTotal + currentCost + rightTotal;

    }

    /**
    * Searches for an item in the tree based on its itemID
    * @param itemID The ID of the item to search for
    * @param root The root node
    * @return The node that matches the given itemID, or null if not found
    */
    public Node searchItem(int itemID, Node node) {

        if (node == null || node.itemID == itemID) {
            return node;
        }

        //Moving left of node recursively until no longer possible
        if (itemID < node.itemID) {
            return searchItem(itemID, node.left);
        }

        //Moving right since moving left is no longer an option
        return searchItem(itemID, node.right);

    }

    /**
    * Deletes a specific node from the tree based on its itemID
    * @param currentNode The current node in the recursion
    * @param itemID The ID of the item to delete
    * @return The updated node after deletion
    */
    public Node deleteNode(Node currentNode, int itemID) {
        if (currentNode == null) return null;

        Node successor;
        Node successorParent;

        //Move node based on itemID to find node
        if (itemID < currentNode.itemID)
        {
            currentNode.left = deleteNode(currentNode.left, itemID);
        }
        else if( itemID > currentNode.itemID)
        {
            currentNode.right = deleteNode(currentNode.right, itemID);
        }
        else { //Node is found

            //Deleting node if it has no children
            if (currentNode.left == null && currentNode.right == null){
                return null;
            }

            //Setting node to left child if it only has a left child
            else if (currentNode.left == null)
            {
                return currentNode.right;
            }

            //Setting node to right child if it only has a right child
            else if (currentNode.right == null)
            {
                return currentNode.left;
            }

            //Performing appropriate changes for if the node has two children to ensure correct structure is kept
            else
            {
                successorParent = currentNode.right;
                successor = currentNode.right;

                while (successor.left != null){
                    successor = successor.left;
                }

                successor.left = currentNode.left;

                return successorParent;
            }

        }

        return currentNode;
    }

    //Function to allow correct calling in main method
    public void deleteItem(int itemID) {

        root = deleteNode(root, itemID);

    }

    //Function to display by level left to right
    public void levelOrderTraversal() {
        //Check for tree being empty
        if (root == null) {
            System.out.println("The tree is empty.");
            return;
        }
    
        //Create a queue to hold nodes at each level
        Queue<Node> queue = new LinkedList<>();
        
        //Add root node to the queue
        queue.offer(root);
    
        //Continue traversal while queue is not empty
        while (!queue.isEmpty()) {
            //Remove the current node from the queue as it will be processed
            Node currentNode = queue.poll();
            System.out.println("Item ID: " + currentNode.itemID + ", Name: " + currentNode.name + ", Cost: " + currentNode.cost);
    
            //If the left child exists, add it to the queue
            if (currentNode.left != null) {
                queue.offer(currentNode.left);
            }
    
            //If the right child exists, add it to the queue
            if (currentNode.right != null) {
                queue.offer(currentNode.right);
            }
        }
    }
    
}