//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        StudentBST stu = new StudentBST();

        stu.root = stu.insert(stu.root, 10, 100, "Betül");
        stu.root = stu.insert(stu.root, 20, 55, "Burak");
        stu.root = stu.insert(stu.root, 50, 60, "Tuğba");
        stu.root = stu.insert(stu.root, 40, 80, "Buğrahan");

        System.out.println("INORDER:");
        stu.inOrder(stu.root);

        System.out.println("\nDELETE 10:");
        stu.root = stu.delete(stu.root, 10);

        System.out.println("INORDER:");
        stu.inOrder(stu.root);

    }
}