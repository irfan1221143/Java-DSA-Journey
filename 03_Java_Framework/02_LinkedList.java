import java.util.LinkedList;
import java.util.Iterator;

class LinkedList
{
    public static void main(String args[])
    {
        LinkedList<Integer> list = new LinkedList<>();

        //Add Elements to List
        list.add(10);   
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        System.out.println(list);

        //Find List Size
        System.out.println(list.size());

        //Remove Element at any Index
        list.remove(2);  
        System.out.println(list);

        //Add 2 different Lists
        LinkedList<Integer> list2 = new LinkedList<>();
        list2.add(60);
        list2.add(70);
        list.addAll(list2);
        System.out.println(list);

        //Remove one list from another list
        list.removeAll(list2);
        System.out.println(list);

        //Clearing of list
        list.clear();
        System.out.println(list.size());

        //Get Element Stored at any index
        System.out.println(list.get(2));

        //Setting of any element at any index
        list.set(0,0)  //Older Element gets replaced
        System.out.println(list);

        //toArray
        Object[] arr = list. toArray();
        for (Object obj: arr) {
        System.out.println(obj);
        }

        //Contains Element
        System.out.println(list.contains(10));

        //Iteration of a list
        Iterator<Integer> iterator = list.iterator();
        while(iterator.hasNext()){
            System.out.println("Element: " + iterator.next());
        }
    }
}
