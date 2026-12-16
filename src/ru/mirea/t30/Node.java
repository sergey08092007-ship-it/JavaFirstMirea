package ru.mirea.t30;
/**
 * Практическая работа №30.
 * Узел бинарного дерева: значение + указатели на левое и правое поддеревья.
 */
public class Node {
    int data;
    Node left;
    Node right;

    public Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}
