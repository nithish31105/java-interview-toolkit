package com.nithish.toolkit.datastructures;

import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

class DataStructuresTest {
    @Test void stackBehavior() {
        ArrayStack<Integer> stack = new ArrayStack<>();
        stack.push(1); stack.push(2);
        assertEquals(2, stack.pop());
        assertEquals(1, stack.peek());
        assertEquals(1, stack.size());
    }
    @Test void queueWraparound() {
        CircularQueue<Integer> queue = new CircularQueue<>(2);
        queue.offer(1); queue.offer(2);
        assertEquals(1, queue.poll());
        queue.offer(3);
        assertEquals(2, queue.poll());
        assertEquals(3, queue.poll());
        assertTrue(queue.isEmpty());
    }
    @Test void emptyOperationsFail() {
        assertThrows(NoSuchElementException.class, () -> new ArrayStack<>().pop());
        assertThrows(NoSuchElementException.class, () -> new CircularQueue<>(1).poll());
    }
}