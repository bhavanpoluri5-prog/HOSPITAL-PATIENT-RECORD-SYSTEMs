/**
 * A simple Binary Search Tree (BST) for Doctor objects keyed by doctor ID.
 */
public class DoctorBST {
    private Node root;

    private static class Node {
        Doctor doctor;
        Node left;
        Node right;

        Node(Doctor doctor) {
            this.doctor = doctor;
        }
    }

    public boolean insert(Doctor doctor) {
        if (root == null) {
            root = new Node(doctor);
            return true;
        }
        return insert(root, doctor);
    }

    private boolean insert(Node node, Doctor doctor) {
        int cmp = doctor.getId().compareTo(node.doctor.getId());
        if (cmp == 0) {
            return false; // duplicate ID not allowed
        }
        if (cmp < 0) {
            if (node.left == null) {
                node.left = new Node(doctor);
                return true;
            }
            return insert(node.left, doctor);
        } else {
            if (node.right == null) {
                node.right = new Node(doctor);
                return true;
            }
            return insert(node.right, doctor);
        }
    }

    public Doctor search(String id) {
        return search(root, id);
    }

    private Doctor search(Node node, String id) {
        if (node == null) {
            return null;
        }
        int cmp = id.compareTo(node.doctor.getId());
        if (cmp == 0) {
            return node.doctor;
        }
        return cmp < 0 ? search(node.left, id) : search(node.right, id);
    }

    public void traverseInOrder() {
        if (root == null) {
            System.out.println("(no doctors registered)");
            return;
        }
        traverseInOrder(root);
    }

    private void traverseInOrder(Node node) {
        if (node == null) {
            return;
        }
        traverseInOrder(node.left);
        System.out.println("  - " + node.doctor);
        traverseInOrder(node.right);
    }
}
