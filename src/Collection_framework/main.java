package Collection_framework;

import java.util.*;

public class main {
    static void main(String[] args) {
        //List or collection interface
        //Arraylist concrete class
        ArrayList<Integer> list = new ArrayList<>();
        //add method
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        System.out.println(list);

        //remove method
        list.remove(0);
        System.out.println(list);

        List<Integer> list2 = new ArrayList<>();
        list2.add(90);
        list2.add(70);
        list2.add(20);
        System.out.println(list2);

        //addAll method
        list.addAll(list2);
        System.out.println(list);

        //removeAll method
        list.removeAll(list2);
        System.out.println(list);

        //size method
        System.out.println(list.size());

        //clear method
        System.out.println("list2 is: " + list2);
        list2.clear();
        System.out.println(list2);
        System.out.println(list2.size());

        //iterator method
        //i want to traverse list using iterator
        Iterator<Integer> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println("Element: " + iterator.next());
        }

        //get method
        List<Integer> list3 = new ArrayList<>();
        list3.add(80);
        list3.add(110);
        list3.add(103);
        System.out.println(list3);
        System.out.println(list3.get(0));
        System.out.println(list3.get(1));
        System.out.println(list3.get(2));


        //set method
        System.out.println("before list3: "+list3);
        list3.set(0,100);
        System.out.println("after list3: "+list3);

        //toArray method
        Object[] arr = list3.toArray();
        for(Object obj : arr){
            System.out.println(obj);
        }

        //contains method
        list3.contains(100);
        System.out.println(list3);//output is true

        //sort method
        list.add(13);
        list.add(6);
        System.out.println(list);
        Collections.sort(list);
        System.out.println(list);//output assending order

        //reverse method
        list.add(5);
        list.add(2);
        System.out.println("before list: "+list);
        Collections.reverse(list);
        System.out.println(list);

        //reverse method
        Collections.sort(list);
        System.out.println("before short list: "+list);
        Collections.sort(list, Collections.reverseOrder());
        System.out.println("after reverseOrder: "+list);//the output of desending order

        //clone method
        ArrayList<Integer> newlist = (ArrayList<Integer>) list.clone();
        System.out.println("newlist: "+newlist);

        //ensureCapacity method
        ArrayList<Integer> marks = new ArrayList<>();
        marks.ensureCapacity(100);

        //isEmpty method
        marks.isEmpty();
        System.out.println(marks);

        //indexof method
        System.out.println(newlist.indexOf(40));
        System.out.println(newlist.indexOf(6));

        //LinkedList
        LinkedList<Integer> linkedlist = new LinkedList<>();
        linkedlist.add(30);
        linkedlist.add(40);
        linkedlist.add(30);
        linkedlist.add(40);
        linkedlist.add(50);
        //lastIndexOf method
        System.out.println("before linkedlist: "+linkedlist);

        System.out.println(linkedlist.lastIndexOf(40));
        System.out.println(linkedlist.lastIndexOf(30));

        //addFirst and addLast method
        LinkedList<Integer> linkedlist2 = new LinkedList<>();
        linkedlist2.add(10);
        System.out.println(linkedlist2);
        linkedlist2.addLast(20);
        System.out.println(linkedlist2);
        linkedlist2.addFirst(5);
        System.out.println(linkedlist2);

//        //removeFirst and removeLast
//        linkedlist2.removeLast();
//        System.out.println(linkedlist2);
//        linkedlist2.removeFirst();
//        System.out.println(linkedlist2);

        //getFirst and getLast
        System.out.println(linkedlist2);
        linkedlist2.getFirst();
        System.out.println(linkedlist2.getFirst());
        System.out.println(linkedlist2.getLast());

        //peek method
        System.out.println(linkedlist2);

        System.out.println(linkedlist2.peek());

        //poll method
        System.out.println(linkedlist2);
        System.out.println(linkedlist2.poll());
        System.out.println(linkedlist2);

        //Stack
        Stack<Integer> stack = new Stack<>();
        //push method
        stack.push(30);
        System.out.println(stack);
        stack.push(40);
        System.out.println(stack);
        stack.push(50);
        System.out.println(stack);

        //pop method
        stack.pop();
        System.out.println(stack);

        //peek method
        System.out.println(stack.peek());

        //search method
        System.out.println(stack);
        System.out.println(stack.search(50));
        System.out.println(stack.search(40));
        System.out.println(stack.search(30));

        //empty method
        System.out.println(stack);
        System.out.println(stack.empty());
    }
}