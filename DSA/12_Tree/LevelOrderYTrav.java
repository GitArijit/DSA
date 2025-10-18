import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class TreeNode {
    int val;
    TreeNode left, right;
    public TreeNode(int val) {
        this.val = val;
        left = right = null;
    }
}

public class LevelOrderYTrav {
    TreeNode root;
    LevelOrderYTrav() {
        root = null;
    }

    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> levels = new ArrayList<List<Integer>>();  //we are having list of list type
        if(root == null) {
            return levels;
        }
        Queue<TreeNode> queue = new LinkedList<TreeNode>();  //list of list type for the Queue
        queue.add(root);  //add the root value in the queue
        int level = 0;    //initially level will be 0
        while(!queue.isEmpty()) {
            levels.add(new ArrayList<Integer>());  //creates new ArrayList   //add new index in the ArrayList     //so we have added that current particular index inside the levels part

            //number of elements we have at each level
            int level_len = queue.size();  //current size of the level

            for(int i=0; i<level_len; i++) {
                TreeNode node = queue.remove();  //after the loop we remove the current value present inside the queue
                levels.get(level).add(node.val); //after removing you get the current level and at that current index you add the current value

                if(node.left != null) {  //check the current node value's left, if not null then add it in the queue
                    queue.add(node.left);
                }
                if(node.right != null) { //check the current node value's right, if not null then add it in the queue
                    queue.add(node.right);
                }
            }
            level++;  //after the first loop increment level by 1
        }
        return levels;
    }

    public static void main(String[] args) {
    LevelOrderYTrav tree = new LevelOrderYTrav();
    tree.root = new TreeNode(1);
    tree.root.left = new TreeNode(2);
    tree.root.right = new TreeNode(3);
    tree.root.left.left = new TreeNode(4);
    tree.root.left.right = new TreeNode(5);

    List<List<Integer>> levels = tree.levelOrder(tree.root);
    for (List<Integer> level : levels) {
        System.out.print(level + " ");
    }
}
}
