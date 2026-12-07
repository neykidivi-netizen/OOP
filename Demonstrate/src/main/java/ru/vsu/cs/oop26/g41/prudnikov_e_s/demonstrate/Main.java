package ru.vsu.cs.oop26.g41.prudnikov_e_s.demonstrate;

import ru.vsu.cs.oop26.g41.prudnikov_e_s.lists.MyCircularList;
import ru.vsu.cs.oop26.g41.prudnikov_e_s.lists.MyDoublyLinkedList;
public class Main {
    public static void main(String[] args) {
        MyDoublyLinkedList<Integer> md = new MyDoublyLinkedList<>();
        MyCircularList<Integer> mc = new MyCircularList<>();
        mc.addLast(1);
        mc.addLast(2);
        mc.addLast(312311);
        System.out.println(mc.rotate());
    }


}
