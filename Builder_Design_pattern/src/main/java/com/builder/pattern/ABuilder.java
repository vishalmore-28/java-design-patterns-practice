package com.builder.pattern;

import com.builder.model.A;

/**
 * Fluent Builder for constructing A instances.
 */
public class ABuilder {

    private int a;
    private int b;

    public ABuilder setA(int a) {
        this.a = a;
        return this;
    }

    public ABuilder setB(int b) {
        this.b = b;
        return this;
    }

    public A build() {
        return new A(this.a, this.b);
    }
}
