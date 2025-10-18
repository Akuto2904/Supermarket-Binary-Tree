public class Node {
    double cost;
    String name;
    int itemID;
    Node left, right;

    //Constructor
    public Node(double cost, String name, int itemID) {
        this.cost = cost;
        this.name = name;
        this.itemID = itemID;
        left = right = null;
    }
}