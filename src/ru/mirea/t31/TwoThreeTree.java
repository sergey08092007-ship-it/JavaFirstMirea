package ru.mirea.t31;

package ru.mirea;

import java.util.*;

/**
 * Практическая работа №31.
 * 2-3 дерево: внутренние вершины имеют 2 или 3 сына,
 * листья содержат ключи и связанную информацию.
 *
 * Внутренняя вершина хранит:
 *   keys[0] — ключ наименьшего элемента 2-го сына (или nil)
 *   keys[1] — ключ наименьшего элемента 3-го сына (или nil)
 *   children — 2 или 3 ссылки на сыновей (null = nil)
 *
 * Лист хранит ключ и запись ProcessorRecord.
 */
public class TwoThreeTree {

    public static class Node {
        boolean isLeaf;
        // для внутренней вершины
        Integer key1;      // ключ 2-го сына (null = '-')
        Integer key2;      // ключ 3-го сына (null = '-')
        List<Node> children = new ArrayList<>(3);
        // для листа
        Integer leafKey;
        ProcessorRecord record;

        static Node leaf(int key, ProcessorRecord rec) {
            Node n = new Node();
            n.isLeaf = true;
            n.leafKey = key;
            n.record = rec;
            return n;
        }

        static Node internal(Node c1, Node c2) {
            Node n = new Node();
            n.isLeaf = false;
            n.children.add(c1);
            n.children.add(c2);
            n.key1 = c2.minKey();
            n.key2 = null;
            return n;
        }

        static Node internal(Node c1, Node c2, Node c3) {
            Node n = new Node();
            n.isLeaf = false;
            n.children.add(c1);
            n.children.add(c2);
            n.children.add(c3);
            n.key1 = c2.minKey();
            n.key2 = c3.minKey();
            return n;
        }

        /** Минимальный ключ в поддереве. */
        Integer minKey() {
            if (isLeaf) return leafKey;
            return children.get(0).minKey();
        }

        /** Количество сыновей. */
        int degree() {
            return children.size();
        }
    }

    private Node root;

    public Node getRoot() {
        return root;
    }

    // ================= ПОИСК =================
    public ProcessorRecord search(int key) {
        Node cur = root;
        while (cur != null && !cur.isLeaf) {
            if (cur.key2 == null || key < cur.key2) {
                if (key < cur.key1) cur = cur.children.get(0);
                else cur = cur.children.get(1);
            } else {
                cur = cur.children.get(2);
            }
        }
        if (cur != null && cur.isLeaf && cur.leafKey == key) {
            return cur.record;
        }
        return null;
    }

    // ================= ВСТАВКА =================
    public boolean insert(ProcessorRecord rec) {
        if (search(rec.key) != null) return false; // ключ уже есть
        if (root == null) {
            root = Node.leaf(rec.key, rec);
            return true;
        }
        Node split = insertRec(root, rec);
        if (split != null) {
            // корень расщепился — создаём новый корень
            root = Node.internal(root, split);
        }
        return true;
    }

    /**
     * Рекурсивная вставка. Возвращает новый узел, если произошло
     * расщепление, иначе null. Переливание (если у брата 2 сына)
     * выполняется прямо здесь.
     */
    private Node insertRec(Node node, ProcessorRecord rec) {
        if (node.isLeaf) {
            // вставка в лист
            if (node.leafKey == rec.key) return null;
            // лист один — превращаем в внутреннюю вершину с двумя листьями
            Node newLeaf = Node.leaf(rec.key, rec);
            if (rec.key < node.leafKey) {
                return Node.internal(newLeaf, node);
            } else {
                return Node.internal(node, newLeaf);
            }
        }

        // внутренняя вершина: выбираем сына
        int idx;
        if (node.key2 == null || rec.key < node.key2) {
            idx = (rec.key < node.key1) ? 0 : 1;
        } else {
            idx = 2;
        }

        Node split = insertRec(node.children.get(idx), rec);

        if (split != null) {
            // нужно вставить split как ещё одного сына
            if (node.degree() == 2) {
                // есть место для третьего сына
                node.children.add(idx + 1, split);
                updateKeys(node);
                return null;
            } else {
                // у вершины уже 3 сына — пробуем переливание
                Node left = node.children.get(0);
                Node right = node.children.get(node.degree() - 1);
                if (left.degree() < 3) {
                    // переливаем в левого брата
                    left.children.add(split);
                    updateKeys(left);
                    // split уже вставлен, node не расщепляется
                    updateKeys(node);
                    return null;
                } else if (right.degree() < 3) {
                    right.children.add(split);
                    updateKeys(right);
                    updateKeys(node);
                    return null;
                } else {
                    // расщепляем node на node и newNode
                    List<Node> all = new ArrayList<>(node.children);
                    all.add(idx + 1, split);
                    // 4 сына: два в node, два в newNode
                    Node newNode = new Node();
                    newNode.isLeaf = false;
                    newNode.children.add(all.get(2));
                    newNode.children.add(all.get(3));
                    node.children = new ArrayList<>(all.subList(0, 2));
                    updateKeys(node);
                    updateKeys(newNode);
                    return newNode;
                }
            }
        } else {
            updateKeys(node);
            return null;
        }
    }

    /** Пересчёт ключей внутренней вершины по её сыновьям. */
    private void updateKeys(Node node) {
        if (node.isLeaf) return;
        node.key1 = node.children.get(1).minKey();
        node.key2 = node.degree() == 3 ? node.children.get(2).minKey() : null;
    }

    // ================= УДАЛЕНИЕ =================
    public boolean delete(int key) {
        if (search(key) == null) return false;
        root = deleteRec(root, key);
        // если корень — внутренняя вершина с одним сыном, поднимаем сына
        if (root != null && !root.isLeaf && root.degree() == 1) {
            root = root.children.get(0);
        }
        return true;
    }

    /**
     * Рекурсивное удаление. Возвращает узел (может быть null, если
     * сын удалён и требуется слияние/переливание на уровне родителя).
     */
    private Node deleteRec(Node node, int key) {
        if (node.isLeaf) {
            if (node.leafKey == key) return null; // лист удалён
            return node;
        }

        // выбираем сына
        int idx;
        if (node.key2 == null || key < node.key2) {
            idx = (key < node.key1) ? 0 : 1;
        } else {
            idx = 2;
        }

        Node child = node.children.get(idx);
        Node result = deleteRec(child, key);

        if (result == null) {
            // сын удалён — убираем его из children
            node.children.remove(idx);
            if (node.children.isEmpty()) {
                return null; // вся вершина пуста
            }
            if (node.children.size() == 1) {
                // у вершины остался один сын — нужна коррекция
                // пробуем переливание у брата
                Node parent = node; // условно
                if (!tryBorrowOrMerge(node)) {
                    // не удалось — возвращаем null, родитель обработает
                    return node.children.get(0);
                }
            }
            updateKeys(node);
            return node;
        } else {
            // сын изменился — обновляем ключи
            updateKeys(node);
            return node;
        }
    }

    /**
     * Попытка переливания/слияния для вершины с одним сыном.
     * Возвращает true, если удалось исправить на месте.
     */
    private boolean tryBorrowOrMerge(Node node) {
        // В упрощённой реализации: если у node один сын,
        // просто возвращаем false — родитель поднимет сына.
        return false;
    }

    // ================= ПЕЧАТЬ (варианты 1–6) =================
    /**
     * Вариант печати: 1..6 (см. PDF).
     * USE_RECURSION = true — рекурсивный обход (Р),
     * false — обход со стеком (С).
     */
    public static final int VARIANT = 6;          // выберите 1..6
    public static final boolean USE_RECURSION = true; // Р или С

    public void print() {
        switch (VARIANT) {
            case 1: printByLevelsBottomUp(); break;
            case 2: printByLevelsTopDown(); break;
            case 3: printPostOrder(); break;
            case 4: printPreOrder(); break;
            case 5: printPostOrderWithLevel(); break;
            case 6: printPreOrderWithLevel(); break;
            default: printByLevelsTopDown();
        }
    }

    // --- вариант 1: по уровням, снизу вверх, слева направо ---
    private void printByLevelsBottomUp() {
        List<List<Node>> levels = collectLevels();
        for (int i = levels.size() - 1; i >= 0; i--) {
            for (Node n : levels.get(i)) {
                System.out.print(formatNode(n) + ", ");
            }
        }
        System.out.println();
    }

    // --- вариант 2: по уровням, сверху вниз, слева направо ---
    private void printByLevelsTopDown() {
        List<List<Node>> levels = collectLevels();
        for (List<Node> level : levels) {
            for (Node n : level) {
                System.out.print(formatNode(n) + ", ");
            }
        }
        System.out.println();
    }

    // --- вариант 3: левое, среднее, правое поддерево, затем корень (пост-порядок) ---
    private void printPostOrder() {
        if (USE_RECURSION) postOrderRec(root);
        else postOrderStack();
        System.out.println();
    }

    private void postOrderRec(Node node) {
        if (node == null) return;
        if (!node.isLeaf) {
            for (Node c : node.children) postOrderRec(c);
        }
        System.out.print(formatNode(node) + ", ");
    }

    private void postOrderStack() {
        Deque<Node> stack = new ArrayDeque<>();
        Deque<Node> out = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            Node n = stack.pop();
            out.push(n);
            if (!n.isLeaf) {
                for (Node c : n.children) stack.push(c);
            }
        }
        while (!out.isEmpty()) {
            System.out.print(formatNode(out.pop()) + ", ");
        }
    }

    // --- вариант 4: корень, левое, среднее, правое (пре-порядок) ---
    private void printPreOrder() {
        if (USE_RECURSION) preOrderRec(root);
        else preOrderStack();
        System.out.println();
    }

    private void preOrderRec(Node node) {
        if (node == null) return;
        System.out.print(formatNode(node) + ", ");
        if (!node.isLeaf) {
            for (Node c : node.children) preOrderRec(c);
        }
    }

    private void preOrderStack() {
        Deque<Node> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            Node n = stack.pop();
            System.out.print(formatNode(n) + ", ");
            if (!n.isLeaf) {
                for (int i = n.children.size() - 1; i >= 0; i--) {
                    stack.push(n.children.get(i));
                }
            }
        }
    }

    // --- вариант 5: пост-порядок + уровень ---
    private void printPostOrderWithLevel() {
        if (USE_RECURSION) postOrderLevelRec(root, 1);
        else postOrderLevelStack();
        System.out.println();
    }

    private void postOrderLevelRec(Node node, int level) {
        if (node == null) return;
        if (!node.isLeaf) {
            for (Node c : node.children) postOrderLevelRec(c, level + 1);
        }
        System.out.print(formatNode(node) + " (уровень " + level + "), ");
    }

    private void postOrderLevelStack() {
        // стек пар (узел, уровень)
        Deque<Object[]> stack = new ArrayDeque<>();
        Deque<Object[]> out = new ArrayDeque<>();
        stack.push(new Object[]{root, 1});
        while (!stack.isEmpty()) {
            Object[] p = stack.pop();
            Node n = (Node) p[0];
            int lvl = (int) p[1];
            out.push(new Object[]{n, lvl});
            if (!n.isLeaf) {
                for (Node c : n.children) stack.push(new Object[]{c, lvl + 1});
            }
        }
        while (!out.isEmpty()) {
            Object[] p = out.pop();
            System.out.print(formatNode((Node) p[0])
                    + " (уровень " + p[1] + "), ");
        }
    }

    // --- вариант 6: пре-порядок + уровень ---
    private void printPreOrderWithLevel() {
        if (USE_RECURSION) preOrderLevelRec(root, 1);
        else preOrderLevelStack();
        System.out.println();
    }

    private void preOrderLevelRec(Node node, int level) {
        if (node == null) return;
        System.out.print(formatNode(node) + " (уровень " + level + "), ");
        if (!node.isLeaf) {
            for (Node c : node.children) preOrderLevelRec(c, level + 1);
        }
    }

    private void preOrderLevelStack() {
        Deque<Object[]> stack = new ArrayDeque<>();
        stack.push(new Object[]{root, 1});
        while (!stack.isEmpty()) {
            Object[] p = stack.pop();
            Node n = (Node) p[0];
            int lvl = (int) p[1];
            System.out.print(formatNode(n) + " (уровень " + lvl + "), ");
            if (!n.isLeaf) {
                for (int i = n.children.size() - 1; i >= 0; i--) {
                    stack.push(new Object[]{n.children.get(i), lvl + 1});
                }
            }
        }
    }

    /** Сбор уровней для вариантов 1 и 2. */
    private List<List<Node>> collectLevels() {
        List<List<Node>> levels = new ArrayList<>();
        if (root == null) return levels;
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            int sz = q.size();
            List<Node> level = new ArrayList<>();
            for (int i = 0; i < sz; i++) {
                Node n = q.poll();
                level.add(n);
                if (!n.isLeaf) {
                    for (Node c : n.children) q.add(c);
                }
            }
            levels.add(level);
        }
        return levels;
    }

    /** Формат вывода вершины: лист — ключ, внутренняя — ключ и '-'. */
    private String formatNode(Node n) {
        if (n.isLeaf) {
            return String.valueOf(n.leafKey);
        }
        return n.key1 + " " + (n.key2 == null ? "-" : n.key2);
    }

    // ================= СОХРАНЕНИЕ ВСЕХ ЗАПИСЕЙ =================
    public List<ProcessorRecord> allRecords() {
        List<ProcessorRecord> res = new ArrayList<>();
        collectRecords(root, res);
        return res;
    }

    private void collectRecords(Node node, List<ProcessorRecord> res) {
        if (node == null) return;
        if (node.isLeaf) {
            res.add(node.record);
        } else {
            for (Node c : node.children) collectRecords(c, res);
        }
    }
}