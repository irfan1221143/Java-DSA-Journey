import java.util.ArrayList;
import java.util.Iterator;

class ArrayList
{
    public static void main(String args[])
    {
        ArrayList<Integer> list = new ArrayList<>();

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
        ArrayList<Integer> list2 = new ArrayList<>();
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

        //Iteration of a list
        Iterator<Integer> iterator = list.iterator();
        while(iterator.hasNext()){
            System.out.println("Element: " + iterator.next());
        }
    }
}
