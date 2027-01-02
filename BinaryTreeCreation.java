import java.util.*;

public class BinaryTreeCreation {

    static class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.data = value;
            this.left = null;
            this.right = null;
        }
    }

    static void levelOrderTraversal(TreeNode root) {

        if (root == null)
            return;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {

            TreeNode curr = q.poll();

            System.out.print(curr.data + " ");

            if (curr.left != null)
                q.offer(curr.left);
            if (curr.right != null)
                q.offer(curr.right);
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

        levelOrderTraversal(root);
    }
}