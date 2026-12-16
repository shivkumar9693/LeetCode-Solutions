class Solution {
    List<String>res=new ArrayList<>();
    Map<Character,String>map=new HashMap<>();
    public List<String> letterCombinations(String digits) {
   if (digits.length() == 0) return res;
        map.put('2',"abc");
        map.put('3',"def");
        map.put('4',"ghi");
        map.put('5',"jkl");
        map.put('6',"mno");
        map.put('7',"pqrs");
        map.put('8',"tuv");
        map.put('9',"wxyz");

        solve(digits,0,"");
        return res;

    }
    void solve(String digits,int pos,String curr){
        if(pos==digits.length()){
            res.add(curr);
            return;
        }
        String digit=map.get(digits.charAt(pos));
        for(int i=0;i<digit.length();i++){
            solve(digits,pos+1,curr+digit.charAt(i));
        }
    }
}