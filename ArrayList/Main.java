package ArrayList;

import java.util.*;

class MyComparator implements Comparator<Integer>{

    @Override
    public int compare(Integer o1, Integer o2) {

        return o2-o1;
    }
}


public class Main {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);

        System.out.println(list.get(0));

        list.remove(0);
        System.out.println(list);

        System.out.println(list.contains(2));

        list.set(0,0);
        System.out.println(list);

        ArrayList<Integer> list2 = new ArrayList<>(1000);
        System.out.println(list2.size());//0
//        System.out.println(list2.get(0));

        List<Integer> list3 = Arrays.asList(1,2,3);
        System.out.println(list2.addAll(list3));

        System.out.println(list2);

        System.out.println(list3.getClass().getName());
        System.out.println(list.getClass().getName());

//        List<Integer> list4 = List.of(1,2,3);
//        list4.add(4);
        list3.sort(null);
        System.out.println(list3);

        Collections.sort(list3);
        System.out.println(list3);

//        Comparator sorting

        list3.sort(new MyComparator());


//        using Lambda expression
        list3.sort((a,b)->b-a);
        System.out.println(list3);

//        using Comparing java8
        Comparator<Integer> comparator = Comparator.comparing(Integer::intValue);

        list3.sort(comparator);
        System.out.println("using Comparing"+list3);

    }

}
