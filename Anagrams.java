package zad2;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class Anagrams {
    private List<String> allWordsList = new ArrayList<>();
    private Map<String, List<String>> groups = new HashMap<>();
    public Anagrams(String allWords){
        loadWords(allWords);
        groupAnagrams();
    }
    public void loadWords(String filename){
        try(Scanner scan = new Scanner(new File(filename))){
            while (scan.hasNext()){
                allWordsList.add(scan.next());
            }
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }
    private void groupAnagrams(){
        for (String w : allWordsList){
            String key = sortLetters(w);
            groups.computeIfAbsent(key, k->new ArrayList<>()).add(w);
        }
    }
    private String sortLetters(String s){
        char[] arr = s.toCharArray();
        Arrays.sort(arr);
        return new String(arr);
    }
    public List<List<String>> getSortedByAnQty(){
        Comparator<List<String>> cmp = new Comparator<List<String>>(){
            @Override
            public int compare(List<String> l1, List<String> l2){
                int cmp = Integer.compare(l2.size(),l1.size());
                if(cmp != 0){
                    return cmp;
                }
                return l1.get(0).compareTo(l2.get(0));
        }
        };
        List<List<String>> sortedGroups = new ArrayList<>(groups.values());
        Collections.sort(sortedGroups,cmp);
        return sortedGroups;
    }

    public String getAnagramsFor(String word){
        if(!allWordsList.contains(word)) {
            System.out.println(word + ": null");
        }

        String key = sortLetters(word);
        List<String> group = groups.get(key);

        List<String> anagrams = group.stream()
                .filter(w->!w.equals(word))
                .sorted(Comparator.naturalOrder())
                .collect(Collectors.toList());
        if (anagrams.isEmpty()){
            return word + ": []";
        }
        return word + ": " + anagrams.toString();
    }
}  
