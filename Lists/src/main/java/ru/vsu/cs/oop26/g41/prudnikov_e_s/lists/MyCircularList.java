package ru.vsu.cs.oop26.g41.prudnikov_e_s.lists;

import java.util.*;

public class MyCircularList<T> implements Iterable<T> {
    private MyCircularList.Node<T> head = null;
    private int size = 0;

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private Node<T> cur = head;
            private int count = 0;

            public boolean hasNext() {
                return count < size;   // кольцо обходим ровно size раз
            }

            public T next() {
                if (!hasNext()) throw new NoSuchElementException();
                T v = cur.value;
                cur = cur.next;
                count++;
                return v;
            }
        };
    }

    private static class Node<E> {
        private E value;
        private MyCircularList.Node<E> prev;
        private MyCircularList.Node<E> next;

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

    private Node<T> getTail() {
        if (head == null || head.prev == null) {
            throw new NullPointerException("List is empty");
        }
        return head.prev;
    }

    public void addLast(T value) {
        MyCircularList.Node<T> node = new MyCircularList.Node<>(value);
        if (isEmpty()) {
            head = node;
            head.next = head;
            head.prev = head;
        } else {
            head.prev.next = node;
            node.prev = head.prev;
            head.prev = node;
            node.next = head;
        }
        size++;
    }

    public void addFirst(T value) {
        MyCircularList.Node<T> node = new MyCircularList.Node<>(value);
        if (isEmpty()) {
            head = node;
            head.next = head;
            head.prev = head;
        } else {
            node.prev = head.prev;
            head.prev.next = node;
            head.prev = node;
            node.next = head;
            head = node;
        }
        size++;
    }

    public void removeFirst() {
        if (isEmpty() || size == 1) {
            head = null;
            size = 0;
        } else {
            head = head.next;
            head.prev = getTail().prev;
            getTail().next = head;
            size--;
        }
    }

    public void removeLast() {
        if (isEmpty() || size == 1) {
            head = null;
            size = 0;
        } else {
            getTail().prev.next = head;
            head.prev = getTail().prev;
            size--;
        }
    }

    public void moveHead(int steps) {
        if (size <= 1 || steps == 0) {
            return;
        }
        if (steps > 0) {
            for (int i = 0; i < steps; i++) {
                head = head.next;
            }
        } else {
            for (int i = 0; i > steps; i--) {
                head = head.prev;
            }
        }
    }

    public void reverse() {
        if (size <= 1) {
            return;
        }

        MyCircularList.Node<T> cur = head;
        for (int i = 0; i < size; i++) {
            MyCircularList.Node<T> temp = cur.next;
            cur.next = cur.prev;
            cur.prev = temp;

            cur = cur.prev;
        }
        head = head.next;
    }

    public List<T> toList() {
        List<T> result = new ArrayList<>(size);
        Node<T> cur = head;
        for (int i = 0; i < size; i++) {
            result.add(cur.value);
            cur = cur.next;
        }
        return result;
    }

    public List<T> toListCount(int countsize) {
        if (isEmpty() && countsize > 0) {
            throw new NoSuchElementException("List is empty");
        }
        List<T> result = new ArrayList<>();
        Node<T> cur = head;
        for (int i = 0; i < countsize; i++) {
            result.add(cur.value);
            cur = cur.next;
        }
        return result;
    }

    private MyCircularList.Node<T> getNode(int index) {
        IndexOutOfBoundsException ex = new IndexOutOfBoundsException();
        if (index < 0 || index >= size) {
            throw ex;
        }
        if (index < (size / 2)) {
            MyCircularList.Node<T> cur = head;
            for (int i = 0; i < index; i++) {
                cur = cur.next;
            }
            return cur;
        } else {
            MyCircularList.Node<T> cur = head.prev;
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

        MyCircularList.Node<T> cur = getNode(index);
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
        MyCircularList.Node<T> cur = head;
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

    public void clear() {
        size = 0;
        head = null;
    }


}
