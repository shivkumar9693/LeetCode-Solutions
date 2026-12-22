class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

    
        if (map.size() <= k) {
            return 0;
        }

        int deletions = 0;

        
        while (map.size() > k) {
            int min = Integer.MAX_VALUE;
            char curr = '\0';

            for (char ch : map.keySet()) {
                if (map.get(ch) < min) {
                    min = map.get(ch);
                    curr = ch;
                }
            }

            deletions += min;  
            map.remove(curr);  
        }

        return deletions;
    }
}
