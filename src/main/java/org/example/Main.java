package org.example;

import java.util.*;


class MyComparator implements Comparator<Integer>{

    @Override
    public int compare(Integer o1, Integer o2) {
        return o2-o1;
    }
}

class StringComapre implements Comparator<String>{

    @Override
    public int compare(String o1, String o2) {
        return o1.length()-o2.length();
    }
}


public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList= new ArrayList<>(10);
//        arrayList.add(2);
//        arrayList.add(2);
//        arrayList.add(2);
//        arrayList.add(2);
//        arrayList.add(2);
//        arrayList.add(2);
//        arrayList.add(2);
//        arrayList.add(2);
//        arrayList.add(2);
//        arrayList.add(2);
//        arrayList.add(2);


//        arrayList.add(3);
//        arrayList.add(1,10);
//        arrayList.set(2,90);
//        for (int x:arrayList)
////            System.out.println(x);
//        System.out.println(arrayList.size());
////        System.out.println(arrayList.get(0));4lodt>+
        List<Integer> list =new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(9);
        list.add(4);
        list.add(7);
        list.add(6);
        System.out.println(list);
        list.remove(1);
        list.remove(Integer.valueOf(1));
        System.out.println(list);
        Collections.sort(list);
        System.out.println(list);
        list.sort(new MyComparator());
        System.out.println(list);

        List<String> list1=Arrays.asList("Aseem","Nav","Tomy","Chaudhary");
        list1.sort(new StringComapre());
        System.out.println(list1);
        list1.sort((a,b)->b.length()-a.length());
        System.out.println(list1);



    }
}