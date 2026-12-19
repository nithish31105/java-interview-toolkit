package com.nithish.toolkit.datastructures;

import java.util.NoSuchElementException;

/** Resizable array-backed generic LIFO stack. */
public class ArrayStack<T> {
    private Object[] elements = new Object[8];
    private int size;

    public void push(T value) {
        if (size == elements.length) elements = java.util.Arrays.copyOf(elements, elements.length * 2);
        elements[size++] = value;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) throw new NoSuchElementException("stack is empty");
        T value = (T) elements[--size];
        elements[size] = null;
        return value;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) throw new NoSuchElementException("stack is empty");
        return (T) elements[size - 1];
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
}