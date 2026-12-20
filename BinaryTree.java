public class BinaryTree {
    TreeNode root;

    public void insert(int data) {
        root = insert(root, data);
    }

    private TreeNode insert(TreeNode node, int data) {
        if (node == null) return new TreeNode(data);   // tempat kosong, taruh di sini
        if (data < node.data) node.left = insert(node.left, data);
        else if (data > node.data) node.right = insert(node.right, data);
        return node;
    }

    public boolean search(int data) {
        TreeNode cur = root;
        while (cur != null) {
            if (data == cur.data) return true;
            cur = (data < cur.data) ? cur.left : cur.right;
        }
        return false;
    }

    // kiri - akar - kanan (hasilnya urut)
    public void inorder(TreeNode node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    // akar - kiri - kanan
    public void preorder(TreeNode node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    // kiri - kanan - akar
    public void postorder(TreeNode node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }
}