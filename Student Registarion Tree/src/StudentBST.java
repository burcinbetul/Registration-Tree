public class StudentBST {
    Node root;

    public StudentBST() {
        root = null;
    }

    // INSERT
    public Node insert(Node root, int id, int grade, String name) {
        if (root == null) {
            return new Node(id, grade, name);
        }

        if (id < root.id) {
            root.left = insert(root.left, id, grade, name);
        } else if (id > root.id) {
            root.right = insert(root.right, id, grade, name);
        }
        // duplicate id gelirse bir şey yapmıyoruz

        return root;
    }

    // INORDER TRAVERSAL
    public void inOrder(Node root) {
        if (root != null) {
            inOrder(root.left);
            System.out.println(root.id + " " + root.name + " " + root.grade);
            inOrder(root.right);
        }
    }

    // SAĞ SUBTREE'NİN EN KÜÇÜĞÜ
    private Node findMin(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    // DELETE (hocanın anlattığı 3 case)
    public Node delete(Node root, int x) {
        if (root == null) {
            return null;
        }

        if (x < root.id) {
            root.left = delete(root.left, x);
        } else if (x > root.id) {
            root.right = delete(root.right, x);
        } else {
            // ---- BULUNDU ----

            // Case 1: Yaprak
            if (root.left == null && root.right == null) {
                return null;
            }

            // Case 2: Tek çocuk
            if (root.left == null) {
                return root.right;
            }
            if (root.right == null) {
                return root.left;
            }

            // Case 3: İki çocuk
            Node successor = findMin(root.right);

            root.id = successor.id;
            root.grade = successor.grade;
            root.name = successor.name;

            root.right = delete(root.right, successor.id);
        }

        return root;
    }
}
