package Collection_framework;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Set_interface {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>();
        set.add(30);
        set.add(15);
        set.add(30);
        set.add(15);
        set.add(30);
        set.add(15);
        set.add(20);
        set.add(20);
        System.out.println(set);
        System.out.println(set.size());

        //retainAll method
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();
        set1.add(1);
        set1.add(2);
        set1.add(3);
        set1.add(4);
        set2.add(3);
        set2.add(4);
        set2.add(5);
        set2.add(6);
        System.out.println(set1);
        set1.retainAll(set2);
        System.out.println(set1);
        System.out.println(set2);
        System.out.println(set1.containsAll(set2));
        System.out.println(set2.containsAll(set1));

        //LinkedHashset
        //isme order se kaam hota hai jo pahle implement huva vo pahle print hoga
        Set<Integer> set3 = new LinkedHashSet<>();
        set3.add(40);
        set3.add(50);
        set3.add(30);
        set3.add(4);
        System.out.println(set3);

        //TreeSet
        //ye assending order mei print karega
        Set<Integer> set4 = new TreeSet<>();
        set4.add(40);
        set4.add(50);
        set4.add(30);
        set4.add(3);
        set4.add(7);
        System.out.println(set4);
    }
}
