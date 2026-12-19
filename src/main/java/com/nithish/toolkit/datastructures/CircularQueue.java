package com.nithish.toolkit.datastructures;

import java.util.NoSuchElementException;

/** Fixed-capacity generic FIFO circular queue. */
public class CircularQueue<T> {
    private final Object[] elements;
    private int head, tail, size;

    public CircularQueue(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be positive");
        elements = new Object[capacity];
    }

    public void offer(T value) {
        if (size == elements.length) throw new IllegalStateException("queue is full");
        elements[tail] = value;
        tail = (tail + 1) % elements.length;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T poll() {
        if (isEmpty()) throw new NoSuchElementException("queue is empty");
        T value = (T) elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return value;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) throw new NoSuchElementException("queue is empty");
        return (T) elements[head];
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
}