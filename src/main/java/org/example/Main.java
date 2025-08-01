package org.example;

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        res.add(new ArrayList<>(List.of(1)));
        for(int i = 1; i < numRows; i++) {
            List<Integer> cur = new ArrayList<>();
            cur.add(1);
            for(int j = 1; j < res.get(i - 1).size(); j++) {
                cur.add(res.get(i - 1).get(j - 1) + res.get(i - 1).get(j));

            }
            cur.add(1);
            res.add(cur);
        }

        return res;
    }
}