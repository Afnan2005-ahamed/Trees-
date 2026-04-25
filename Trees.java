import java.util.Scanner;

class Node {
    int empNo;
    String name;
    Node leftChild;
    Node rightChild;

    public Node(int empNo, String name) {
        this.empNo = empNo;
        this.name = name;
        this.leftChild = null;
        this.rightChild = null;
    }

    public void displayNode() {
        System.out.println("Employee Number: " + empNo + ", Name: " + name);
    }
}

class Tree {
    private Node root;

    public Tree() {
        root = null;
    }

    public Node find(int emp) {
        Node current = root;

        while (current != null) {
            if (emp == current.empNo) {
                return current;
            } else if (emp < current.empNo) {
                current = current.leftChild;
            } else {
                current = current.rightChild;
            }
        }

        return null;
    }

    public void insert(int emp, String name) {
        Node newNode = new Node(emp, name);

        if (root == null) {
            root = newNode;
            return;
        }

        Node current = root;
        Node parent;

        while (true) {
            parent = current;

            if (emp < current.empNo) {
                current = current.leftChild;

                if (current == null) {
                    parent.leftChild = newNode;
                    return;
                }
            } else {
                current = current.rightChild;

                if (current == null) {
                    parent.rightChild = newNode;
                    return;
                }
            }
        }
    }

    public void inOrder() {
        inOrderRecursive(root);
    }

    private void inOrderRecursive(Node localRoot) {
        if (localRoot != null) {
            inOrderRecursive(localRoot.leftChild);
            localRoot.displayNode();
            inOrderRecursive(localRoot.rightChild);
        }
    }

    public void preOrder() {
        preOrderRecursive(root);
    }

    private void preOrderRecursive(Node localRoot) {
        if (localRoot != null) {
            localRoot.displayNode();
            preOrderRecursive(localRoot.leftChild);
            preOrderRecursive(localRoot.rightChild);
        }
    }

    public void postOrder() {
        postOrderRecursive(root);
    }

    private void postOrderRecursive(Node localRoot) {
        if (localRoot != null) {
            postOrderRecursive(localRoot.leftChild);
            postOrderRecursive(localRoot.rightChild);
            localRoot.displayNode();
        }
    }

    public Node findRecursive(int emp) {
        return findRecursiveHelper(root, emp);
    }

    private Node findRecursiveHelper(Node localRoot, int emp) {
        if (localRoot == null) {
            return null;
        }

        if (emp == localRoot.empNo) {
            return localRoot;
        } else if (emp < localRoot.empNo) {
            return findRecursiveHelper(localRoot.leftChild, emp);
        } else {
            return findRecursiveHelper(localRoot.rightChild, emp);
        }
    }

    public void deleteAll() {
        root = null;
        System.out.println("All nodes deleted successfully.");
    }
}

class TreeApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Tree tree = new Tree();

        tree.insert(149, "Anusha");
        tree.insert(167, "Kosala");
        tree.insert(47, "Dinusha");
        tree.insert(66, "Mihiri");
        tree.insert(159, "Jayani");
        tree.insert(118, "Nimal");
        tree.insert(195, "Nishantha");
        tree.insert(34, "Avodya");
        tree.insert(105, "Bimali");
        tree.insert(133, "Sampath");

        System.out.println("Inorder Traversal:");
        tree.inOrder();

        System.out.println("\nPreorder Traversal:");
        tree.preOrder();

        System.out.println("\nPostorder Traversal:");
        tree.postOrder();

        System.out.print("\nEnter employee number to search: ");
        int empNo = input.nextInt();

        Node foundNode = tree.findRecursive(empNo);

        if (foundNode != null) {
            System.out.println("Employee found:");
            foundNode.displayNode();
        } else {
            System.out.println("Employee not found.");
        }

        System.out.println("\nDeleting all nodes...");
        tree.deleteAll();

        System.out.println("\nTree after deleting all nodes:");
        tree.inOrder();

        input.close();
    }
}
