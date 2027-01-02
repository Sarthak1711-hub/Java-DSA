
import java.util.*;

public class ModifiedLevelOrderTraversal {

    static class TreeNode {
        int data;
        TreeNode left, right;

        TreeNode(int value) {
            data = value;
        }
    }

    static void modifiedLevelOrderTraversal(TreeNode root) {

        if (root == null) return;

        Queue<TreeNode> q = new LinkedList<>();

        q.offer(root);
        q.offer(null);

        while (!q.isEmpty()) {

            TreeNode front = q.poll();

            if (front == null) {

                System.out.println();

                if (!q.isEmpty())
                    q.offer(null);

            } else {

                System.out.print(front.data + " ");

                if (front.left != null)
                    q.offer(front.left);

                if (front.right != null)
                    q.offer(front.right);
            }
        }
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        modifiedLevelOrderTraversal(root);
    }
}