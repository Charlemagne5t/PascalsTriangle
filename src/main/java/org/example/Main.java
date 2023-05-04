package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Solution().generate(5));
    }
}

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> listOfLists = new ArrayList<>();
        if(numRows == 1)  {
            listOfLists.add(List.of(1));
            return listOfLists;
        }

        listOfLists.add(List.of(1));

        int level = 1;

        while(level != numRows){
            List<Integer> previousList = listOfLists.get(listOfLists.size() - 1);
            List<Integer> currentList = new ArrayList<>();
            currentList.add(1);
            for (int i = 1; i < previousList.size(); i++) {
                currentList.add(previousList.get(i) + previousList.get(i - 1));
            }
            currentList.add(1);
            listOfLists.add(currentList);
            level++;
        }
        return listOfLists;
    }


}