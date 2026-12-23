import java.util.List;
import java.util.ArrayList;

public class Anagrams {


    public static void main(String[] args){

        List<String> row1 = List.of("tea");
        List<String> row2 = List.of("bat", "tab");
        
        List<List<String>> listOfLists = new ArrayList<>();
        listOfLists.add(row1);
        listOfLists.add(row2);

        String[] strs = {"eat","tea","tan","ate","nat","bat"};

        Anagrams a = new Anagrams();
        //listOfLists = a.groupAnagrams(strs);

        for (List rows : listOfLists){
            rows.stream().forEach(System.out::println);
        }

    }
    public List<List<String>> groupAnagrams(String[] strs) {

        List<String> row1 = List.of("tea");
        List<String> row2 = List.of("bat", "tab");
        List<List<String>> listOfLists = new ArrayList<>();
        listOfLists.add(row1);
        listOfLists.add(row2);

        return listOfLists;
    }
    
}
