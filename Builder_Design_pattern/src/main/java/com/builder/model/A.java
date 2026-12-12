package com.builder.model;

/**
 * Simple immutable value pair built via ABuilder.
 */
public class A {

    private final int a;
    private final int b;

    public A(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public int getA() {
        return a;
    }

    public int getB() {
        return b;
    }

    @Override
    public String toString() {
        return "A [a=" + a + ", b=" + b + "]";
    }
}
