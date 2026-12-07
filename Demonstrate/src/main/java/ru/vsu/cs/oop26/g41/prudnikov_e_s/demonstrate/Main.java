package ru.vsu.cs.oop26.g41.prudnikov_e_s.demonstrate;

import ru.vsu.cs.oop26.g41.prudnikov_e_s.lists.MyCircularList;
import ru.vsu.cs.oop26.g41.prudnikov_e_s.lists.MyDoublyLinkedList;

public class Main {
    public static void main(String[] args) {
        MyCircularList<Integer> list = new MyCircularList<>();

        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        System.out.println("addLast: " + list.toString());

        list.addFirst(4);
        System.out.println("addFirst: " + list.toString());

        list.removeFirst();
        System.out.println("после removeFirst: " + list.toString());

        list.moveHead(-2);
        System.out.println("+1 " + list.toString());

        System.out.println(list.toList());
    }
}