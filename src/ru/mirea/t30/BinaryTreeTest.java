package ru.mirea.t30;
/**
 * Практическая работа №30.
 * Демонстрация работы бинарного дерева:
 * построение по рисунку 1 (8, 4, 12, 2, 6, 10, 14, 1, 3, 5, 7, 9, 11, 13, 15).
 */
public class BinaryTreeTest {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        // строим дерево, аналогичное рисунку 1 из PDF
        int[] values = {8, 4, 12, 2, 6, 10, 14, 1, 3, 5, 7, 9, 11, 13, 15};
        for (int v : values) {
            tree.insert(v);
        }

        System.out.println("Симметричный обход (in-order):");
        tree.inorder();

        System.out.println("Прямой обход (pre-order):");
        tree.preorder();

        System.out.println("Обратный обход (post-order):");
        tree.postorder();

        System.out.println("Высота дерева: " + tree.height());
        System.out.println("Ширина дерева: " + tree.width());

        System.out.println("Поиск 7:  " + tree.lookup(7));
        System.out.println("Поиск 10: " + tree.lookup(10));
        System.out.println("Поиск 99: " + tree.lookup(99));

        System.out.println("\n«Зеркальное» отражение дерева...");
        tree.reverse();
        System.out.println("Симметричный обход после отражения:");
        tree.inorder();
    }
}
