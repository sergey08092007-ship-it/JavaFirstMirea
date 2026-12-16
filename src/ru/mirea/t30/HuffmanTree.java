package ru.mirea.t30;

import java.util.PriorityQueue;

/**
 * Практическая работа №30.
 * Алгоритм Хаффмана: на каждом шаге выбираются и складываются
 * два наименьших листа. Реализация через PriorityQueue.
 */
public class HuffmanTree {

    static class HuffNode implements Comparable<HuffNode> {
        int freq;
        char ch;
        HuffNode left, right;

        HuffNode(int freq, char ch) {
            this.freq = freq;
            this.ch = ch;
        }

        HuffNode(int freq, HuffNode left, HuffNode right) {
            this.freq = freq;
            this.left = left;
            this.right = right;
        }

        boolean isLeaf() {
            return left == null && right == null;
        }

        @Override
        public int compareTo(HuffNode o) {
            return Integer.compare(this.freq, o.freq);
        }
    }

    private HuffNode root;

    /** Построение дерева Хаффмана по массиву частот символов. */
    public void build(int[] freqs, char[] chars) {
        PriorityQueue<HuffNode> pq = new PriorityQueue<>();
        for (int i = 0; i < freqs.length; i++) {
            pq.add(new HuffNode(freqs[i], chars[i]));
        }

        while (pq.size() > 1) {
            HuffNode left = pq.poll();
            HuffNode right = pq.poll();
            HuffNode parent = new HuffNode(left.freq + right.freq, left, right);
            pq.add(parent);
        }
        root = pq.poll();
    }

    /** Вывод кодов Хаффмана (0 — лево, 1 — право). */
    public void printCodes() {
        printCodesRec(root, "");
    }

    private void printCodesRec(HuffNode node, String code) {
        if (node == null) return;
        if (node.isLeaf()) {
            System.out.println("'" + node.ch + "' (" + node.freq
                    + "): " + (code.isEmpty() ? "0" : code));
        } else {
            printCodesRec(node.left, code + "0");
            printCodesRec(node.right, code + "1");
        }
    }

    public static void main(String[] args) {
        // пример из PDF: a=12, b=4, c=15, d=8, e=25
        char[] chars = {'a', 'b', 'c', 'd', 'e'};
        int[] freqs = {12, 4, 15, 8, 25};

        HuffmanTree ht = new HuffmanTree();
        ht.build(freqs, chars);
        System.out.println("Коды Хаффмана для символов a,b,c,d,e:");
        ht.printCodes();

        // пример из рисунка 4 PDF: 2,3,5,7,11,13,17,19,23,29,31,37,41
        System.out.println("\nАлгоритм Хаффмана для набора листьев из рисунка 4:");
        int[] leafFreqs = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41};
        char[] leafChars = new char[leafFreqs.length];
        for (int i = 0; i < leafChars.length; i++) {
            leafChars[i] = (char) ('A' + i);
        }
        HuffmanTree ht2 = new HuffmanTree();
        ht2.build(leafFreqs, leafChars);
        ht2.printCodes();
    }
}