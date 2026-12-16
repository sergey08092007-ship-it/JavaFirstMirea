package ru.mirea.t30;
/**
 * Практическая работа №30.
 * Реализация бинарного дерева поиска (BST) и основных операций:
 * вставка, поиск (lookup), высота (height), ширина (width),
 * «зеркальное» отражение (reverse), обходы.
 */
public class BinaryTree {
    private Node root;

    public BinaryTree() {
        root = null;
    }

    // ---------- ВСТАВКА (BST: меньше — влево, больше — вправо) ----------
    public void insert(int value) {
        root = insertRec(root, value);
    }

    private Node insertRec(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }
        if (value < node.data) {
            node.left = insertRec(node.left, value);
        } else if (value > node.data) {
            node.right = insertRec(node.right, value);
        }
        // если значение равно — ничего не добавляем (дубликаты не нужны)
        return node;
    }

    // ---------- ПОИСК УЗЛА (аналог lookup из листинга 4 PDF) ----------
    public boolean lookup(int target) {
        return lookupRec(root, target);
    }

    private boolean lookupRec(Node node, int target) {
        if (node == null) {
            return false;
        }
        if (target == node.data) {
            return true;
        }
        if (target < node.data) {
            return lookupRec(node.left, target);
        } else {
            return lookupRec(node.right, target);
        }
    }

    // ---------- ВЫСОТА ДЕРЕВА (листинг 2 PDF) ----------
    public int height() {
        return heightRec(root);
    }

    private int heightRec(Node node) {
        if (node == null) {
            return 0;
        }
        int h1 = heightRec(node.left);
        int h2 = heightRec(node.right);
        return Math.max(h1, h2) + 1;
    }

    // ---------- ШИРИНА ДЕРЕВА (листинг 5 PDF: макс. узлов на одной высоте) ----------
    public int width() {
        int maxWidth = 0;
        int h = height();
        for (int level = 1; level <= h; level++) {
            maxWidth = Math.max(maxWidth, countAtLevel(root, level));
        }
        return maxWidth;
    }

    private int countAtLevel(Node node, int level) {
        if (node == null) return 0;
        if (level == 1) return 1;
        return countAtLevel(node.left, level - 1)
                + countAtLevel(node.right, level - 1);
    }

    // ---------- «ЗЕРКАЛЬНОЕ» ОТРАЖЕНИЕ (листинг 3 PDF) ----------
    public void reverse() {
        reverseRec(root);
    }

    private void reverseRec(Node node) {
        if (node == null) return;

        // меняем местами левое и правое поддеревья
        Node temp = node.left;
        node.left = node.right;
        node.right = temp;

        // рекурсивно повторяем для поддеревьев
        reverseRec(node.left);
        reverseRec(node.right);
    }

    // ---------- ОБХОДЫ ----------
    /** Симметричный (in-order) обход — даёт отсортированную последовательность. */
    public void inorder() {
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(Node node) {
        if (node == null) return;
        inorderRec(node.left);
        System.out.print(node.data + " ");
        inorderRec(node.right);
    }

    /** Прямой (pre-order) обход. */
    public void preorder() {
        preorderRec(root);
        System.out.println();
    }

    private void preorderRec(Node node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preorderRec(node.left);
        preorderRec(node.right);
    }

    /** Обратный (post-order) обход. */
    public void postorder() {
        postorderRec(root);
        System.out.println();
    }

    private void postorderRec(Node node) {
        if (node == null) return;
        postorderRec(node.left);
        postorderRec(node.right);
        System.out.print(node.data + " ");
    }

    public Node getRoot() {
        return root;
    }
}
