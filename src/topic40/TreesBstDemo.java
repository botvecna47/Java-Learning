public class TreesBstDemo {
    static class TreeNode { int val; TreeNode left, right; TreeNode(int v){val=v;} }

    static void insert(TreeNode[] rootRef, int v){
        TreeNode r = rootRef[0];
        if (r == null) { rootRef[0] = new TreeNode(v); return; }
        TreeNode cur = r;
        while (true) {
            if (v < cur.val) {
                if (cur.left == null) { cur.left = new TreeNode(v); return; }
                cur = cur.left;
            } else {
                if (cur.right == null) { cur.right = new TreeNode(v); return; }
                cur = cur.right;
            }
        }
    }

    static void inorder(TreeNode n){ if(n==null) return; inorder(n.left); System.out.print(n.val+" "); inorder(n.right); }
    static int maxDepth(TreeNode n){ return n==null?0:1+Math.max(maxDepth(n.left), maxDepth(n.right)); }

    public static void main(String[] args){
        TreeNode[] root = new TreeNode[1];
        for (int v : new int[]{5,3,7,2,4,6,8}) insert(root, v);
        inorder(root[0]); System.out.println();
        System.out.println("depth=" + maxDepth(root[0]));
    }
}
