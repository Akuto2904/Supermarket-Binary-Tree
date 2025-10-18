import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Create data structures
        Tree itemTree = new Tree();
        Scanner scanner = new Scanner(System.in);
        int choice;

        //Looping menu
        do {
            //Display the menu and read user choice
            System.out.println("===== Menu =====");
            System.out.println("1. Add an item");
            System.out.println("2. Display the tree");
            System.out.println("3. Search for an item");
            System.out.println("4. Display total cost of all items");
            System.out.println("5. Delete an item");
            System.out.println("6. Display tree level by level");
            System.out.println("99. Exit");
            System.out.println("===== Menu =====");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            //Determine what to do based on user choice
            switch (choice) {

                //Add an item
                case 1:
                    System.out.print("Enter the item ID: ");
                    int itemID = scanner.nextInt();
                    scanner.nextLine(); //Use up the empty space
                    System.out.print("Enter the item name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter the item cost: ");
                    double cost = scanner.nextDouble();

                    //Insert the item into the tree
                    itemTree.insert(cost, name, itemID);
                    break;

                //Display the tree in asc order
                case 2:
                    System.out.println("Displaying all items in the tree (in ascending order by itemID):");
                    itemTree.displayTree(itemTree.root);
                    break;

                //Search for an item
                case 3:
                    System.out.print("Enter the item ID to search for: ");
                    itemID = scanner.nextInt();
                    Node foundNode = itemTree.searchItem(itemID, itemTree.root);
                    if (foundNode != null) {
                        System.out.println("Item found: ");
                        System.out.println("Item ID: " + foundNode.itemID + ", Name: " + foundNode.name + ", Cost: " + foundNode.cost);
                    } else {
                        System.out.println("Item with ID " + itemID + " was not found.");
                    }
                    break;

                //Display total cost of all items
                case 4:
                    double totalCost = itemTree.totalCost(itemTree.root);
                    System.out.println("The total cost of all items is: $" + totalCost);
                    break;

                //Delete an item
                case 5:
                    System.out.print("Enter the item ID to delete: ");
                    itemID = scanner.nextInt();
                    itemTree.deleteItem(itemID);
                    System.out.println("Item with ID " + itemID + " has been deleted (if it existed).");
                    break;

                //Level Order Traversal of tree
                case 6:
                    System.out.println("Displaying all items in the tree (in by level on the tree):");
                    itemTree.levelOrderTraversal();
                    break;

                //Exit the program
                case 99:
                    System.out.println("Exiting the program.");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 6, or 99 to exit the program");
            }

            System.out.println();

        } while (choice != 99);

        scanner.close();
    }
}