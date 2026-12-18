class Solution {
    List<String>res=new ArrayList<>();
    Map<Character,String>map=new HashMap<>();

    public List<String> letterCombinations(String digits) {
        map.put('2',"abc");
        map.put('3',"def");
        map.put('4',"ghi");
        map.put('5',"jkl");
        map.put('6',"mno");
        map.put('7',"pqrs");
        map.put('8',"tuv");
        map.put('9',"wxyz");


        sol(digits,0,"");
        return res;

    }
    void sol(String digit,int pos,String result){
        if(pos==digit.length()){
            res.add(result);
            return;
        }

        String curr=map.get(digit.charAt(pos));

        for(int i=0;i<curr.length();i++){
            sol(digit,pos+1,result+curr.charAt(i));
        }
    }
}