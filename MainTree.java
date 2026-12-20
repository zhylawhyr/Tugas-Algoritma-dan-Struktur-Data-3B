public class MainTree {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        int[] data = {50, 30, 70, 20, 40, 60, 80};
        for (int x : data) tree.insert(x);
        System.out.print("Inorder  : "); tree.inorder(tree.root);   System.out.println();
        System.out.print("Preorder : "); tree.preorder(tree.root);  System.out.println();
        System.out.print("Postorder: "); tree.postorder(tree.root); System.out.println();

        System.out.println("Cari 40: " + tree.search(40));
        System.out.println("Cari 99: " + tree.search(99));
    }
}