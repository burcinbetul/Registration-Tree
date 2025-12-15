public class Node {
    int id;
    int grade;
    String name;

    Node left;
    Node right;

    public Node(int id, int grade, String name) {
        this.id = id;
        this.grade = grade;
        this.name = name;
        left = null;
        right = null;
    }
}
