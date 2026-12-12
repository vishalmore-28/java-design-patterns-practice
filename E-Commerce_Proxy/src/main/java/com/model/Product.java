package com.model;

/**
 * Immutable catalog product representation.
 */
public record Product(int id, String name, double price) {
}
