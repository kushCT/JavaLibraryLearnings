package Tree;

import com.sun.source.tree.Tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) {
        this.val = val;
    }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

public class TreeImplementation {
    public static TreeNode createTreeByQueue(Integer[] arr) {
        if (arr == null || arr.length == 0 || arr[0] == null) {
            return null;
        }
        TreeNode root = new TreeNode(arr[0]);
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        int index = 1;
        while (index < arr.length && !q.isEmpty()) {
            TreeNode current = q.poll();
            if (index < arr.length && arr[index] != null) {
                current.left = new TreeNode(arr[index]);
                q.offer(current.left);
            }
            index++;
            if (index < arr.length && arr[index] != null) {
                current.right = new TreeNode(arr[index]);
                q.offer(current.right);
            }
            index++;
        }
        return root;
    }

    public static TreeNode createTree(Integer[] arr, int index) {
        if (index >= arr.length) {
            return null;
        }

        if (arr[index] == null) {
            return null;
        }

        TreeNode node = new TreeNode(arr[index]);
        node.left = createTree(arr, 2 * index +1);
        node.right = createTree(arr, 2 * index +2);
        return node;
    }

    public static List<Integer> treeToArray(TreeNode root) {
        List<Integer> result = new ArrayList<>();

        if (root == null) return result;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {
            TreeNode node = q.poll();

            if (node != null) {
                result.add(node.val);
                q.offer(node.left);
                q.offer(node.right);
            } else {
                result.add(null);
            }
        }
        return result;
    }

    public static List<Integer> treeToHeapArray(TreeNode node, List<Integer> arr, int index) {
        if (node == null) return arr;

        while (arr.size() <= index) {
            arr.add(null);
        }
        arr.set(index, node.val);
        treeToHeapArray(node.left, arr, 2 * index + 1);
        treeToHeapArray(node.right, arr, 2 * index + 2);
        return arr;
    }

    private static void dfs(TreeNode root) {
        if (root == null) return;
        if (root.left!=null) dfs(root.left);
        System.out.println("Node is " + root.val);
        if (root.right!=null) dfs(root.right);
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        Integer[] root2 = {3,9,20,null,null,15,7};
        TreeNode treeByQueue = createTreeByQueue(root2);
        TreeNode treeByHeap = createTree(root2, 0);

        List<Integer> arr = treeToArray(treeByHeap);
        List<Integer> arr2 = treeToHeapArray(treeByHeap, new ArrayList<>(), 0);
        System.out.println(arr2);
//        dfs(treeByHeap);
    }
}
