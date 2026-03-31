import java.util.ArrayList;
public class arraylist {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Gargee");
        names.add("Alice");
        names.add("Bob");
     names.add(1,"Millie");
     System.out.println("Element at index 1 : "+names.get(1));
     names.set(2, "Charlie");
        names.remove("Mike");
     names.remove(0);
      for (String name : names) {
           System.out.println(name); 
    } 
     System.out.println("size of arraylist: "+names.size());
        if(names.contains("alice")) {
            System.out.println("Alice is present");
        }
        names.clear();
        System.out.println("Is ArrayList empty? " +  names.isEmpty());
    }
}
//size is number of elements, capacity is total slots