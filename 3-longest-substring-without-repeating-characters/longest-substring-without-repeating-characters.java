class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer>map=new HashMap<>();

        int l=0,r=0;
        int max=0;
        while(r<s.length()){
            char curr=s.charAt(r);

            if(map.containsKey(curr)){
                int nextMove=map.get(curr);
                while(l<=nextMove){
                    map.remove(s.charAt(l));
                    l++;
                }

            }
            max=Math.max(max,r-l+1);
            map.put(s.charAt(r),r);
            r++;
        }
        return max;
    }
}