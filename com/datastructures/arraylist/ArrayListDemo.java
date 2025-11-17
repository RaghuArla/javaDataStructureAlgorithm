package com.datastructures.arraylist;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {
    public static void main(String[] args) throws NoSuchFieldException, IllegalAccessException {

        ArrayList<Integer> al = new ArrayList<>(4);
        ArrayList<String>  as = new ArrayList<>(Arrays.asList("raghu","ammu","ram"));

        System.out.println("intial arraylist al size: "+al.size());
        System.out.println("intial arraylist al data : "+al);

        System.out.println("intial arraylist as data : "+as);
        System.out.println("intial arraylist as size: "+as.size());


        al.add(1); //[1]   --> Time & Space complexity:  Amortized O(1)
        al.add(2); //[1,2]
        al.add(2, 3); //[1,2,3]  -> Time : O(N) , Space complexity:  Amortized O(1)
       // al.add(4, 5);  Exception in thread "main" java.lang.IndexOutOfBoundsException: Index: 4, Size: 3
        System.out.println("Size after 5th elements inserted: "+al.size());


        ArrayList<Integer> al2 = new ArrayList<>();
        al2.add(1);  //[1]
        al2.add(2);  //[1,2]
        al2.add(1,3);  //[1,3,2]
       // al2.add(4, 5); Exception in thread "main" java.lang.IndexOutOfBoundsException: Index: 4, Size: 3


        //accessing elements in array list
        ArrayList<String> strList = new ArrayList<String>();
        strList.add("a");  //[a]
        strList.add("b");  //["a","b"]
        strList.add("c");  //["a","b","c"]
        strList.add("d");
        strList.add("e");
        strList.add("f");



        System.out.println(strList.get(0));
        System.out.println(strList.get(2));


        //traversing array list
        traverse(strList);

        //sraech element
        searchElement(strList, "d");

        //remove element
        removeElement(strList, "d");


    }


    //Time C:  O(N)
    //Space C : O(1)
    private static void searchElement(List<String> sList,String search) {
        System.out.println("using traditional for loop");

        for(String str : sList){   //O(N)
            if("d".equals(str)){
                System.out.println("The Element is found ");
                break;
            }
        }

        int index= sList.indexOf(search);
        System.out.println("The element found at index: "+index);
    }


    // TC : o(n)
    // SpC: o(1)
    //here   remove ( int index )  & remove(Object obj)
    //elements will shift when we remove any element.
    private static void removeElement(List<String> sList, String  str) {

        sList.remove(str);
        System.out.println("After remove from sLits: "+sList);

        ArrayList<Integer> numList = new ArrayList<Integer>(Arrays.asList(1,2,3,4,5,6,7));
        System.out.println("numList size: "+numList.size());
        Object isRemove= numList.remove(1);
        boolean isRemoved= numList.remove(Integer.valueOf(2));
        System.out.println(isRemove + " \t "+isRemoved);
        System.out.println("numList size : "+numList.size());
        System.out.println("After remove numList : "+numList);


    }


    //Time C:  O(N)
    //Space C : O(1)
    private static void traverse(List<String> sList) {
        System.out.println("using traditional for loop");
        for(int i= 0; i< sList.size(); i++){ //O(N)
            System.out.print(sList.get(i)+" ");
        }
        System.out.println("\nusing for each");
        for(String str : sList){   //O(N)
            System.out.print(str+" ");
        }
        System.out.println("\nUsing iterator");
        Iterator<String> stringIterator = sList.iterator();
        while(stringIterator.hasNext()){
            System.out.print(stringIterator.next()+" ");
        }
    }
}
