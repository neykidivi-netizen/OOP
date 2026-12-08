package ru.vsu.cs.oop26.g41.prudnikov_e_s.lists;

import java.util.*;

public class MyDoublyLinkedList<T> implements Iterable<T>{
    private Node<T> head = null;
    private Node<T> tail = null;
    private int size = 0;

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private Node<T> cur = head;

            public boolean hasNext() {
                return cur != null;
            }

            public T next() {
                if (!hasNext()) throw new NoSuchElementException();
                T v = cur.value;
                cur = cur.next;
                return v;
            }
        };
    }

    private static class Node<E> {
        private E value;
        private Node<E> prev;
        private Node<E> next;

        Node(E value) {
            this.value = value;
        }
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void addLast(T value) {
        Node<T> node = new Node<>(value);
        if (isEmpty()) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
        size++;
    }

    public void addFirst(T value) {
        Node<T> node = new Node<>(value);
        if (isEmpty()) {
            head = node;
            tail = node;
        } else {
            head.prev = node;
            node.next = head;
            head = node;
        }
        size++;
    }

    public void removeFirst() {
        if (isEmpty() || size == 1) {
            head = null;
            tail = null;
            size = 0;
        } else {
            head = head.next;
            head.prev = null;
            size--;
        }
    }

    public void removeLast() {
        if (isEmpty() || size == 1) {
            head = null;
            tail = null;
            size = 0;
        } else {
            tail = tail.prev;
            tail.next = null;
            size--;
        }
    }

    public List<T> toList() {
        List<T> result = new ArrayList<>(size);
        for (T value : this) {
            result.add(value);
        }
        return result;
    }

    public List<T> toListCount(int countsize) {
        List<T> result = new ArrayList<>();
        Iterator<T> it = iterator();
        for (int i = 0; i < countsize; i++) {
            if (!it.hasNext()) {
                it = iterator();
            }
            result.add(it.next());
        }
        return result;
    }

    private Node<T> getNode(int index) {
        IndexOutOfBoundsException ex = new IndexOutOfBoundsException();
        if (index < 0 || index >= size) {
            throw ex;
        }
        if (index < (size / 2)) {
            Node<T> cur = head;
            for (int i = 0; i < index; i++) {
                cur = cur.next;
            }
            return cur;
        } else {
            Node<T> cur = tail;
            for (int i = size - 1; i > index; i--) {
                cur = cur.prev;
            }
            return cur;
        }
    }

    public T get(int index) {
        return getNode(index).value;
    }

    public void remove(int index) {
        IndexOutOfBoundsException ex = new IndexOutOfBoundsException();
        if (index < 0 || index >= size) {
            throw ex;
        }

        Node<T> cur = getNode(index);
        if (index == 0) {
            removeFirst();
        } else if (index == (size - 1)) {
            removeLast();
        } else {
            cur.prev.next = cur.next;
            cur.next.prev = cur.prev;
            size--;
        }

    }

    public int indexOf(T value) {
        Node<T> cur = head;
        for (int i = 0; i < size; i++) {
            if (Objects.equals(cur.value, value)) {
                return i;
            } else {
                cur = cur.next;
            }
        }
        return -1;
    }

    public boolean contains(T value) {
        return indexOf(value) >= 0;
    }

    public void clear(){
        size = 0;
        head = null;
        tail = null;
    }

}
