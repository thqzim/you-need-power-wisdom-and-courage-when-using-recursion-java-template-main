package org.example;

public class TriangleNumberCalculator {
    public int value(int n) {
        if (n <= 1) {
            return n;
        }
        return n + value(n-1);
    }

    public int add(int n, int m) {
        return value(n) + value(m);
    }

    public int subtract(int n, int m) {
        return value(n) - value(m);
    }

    public int multiply(int n, int m) {
        return value(n) * value(m);
    }

    public double divide(int n, int m) {
        return (double) value(n) / value(m);
    }

    public java.util.List<Integer> sequence(int n) {
        java.util.List<Integer> list = new java.util.ArrayList<>();
        sequenceHelper(n, list);
        return list;
    }

    private void sequenceHelper(int n, java.util.List<Integer> list) {
        if (n == 0) {
            return;
        }
        sequenceHelper(n - 1, list);
        list.add(value(n));
    }
}
