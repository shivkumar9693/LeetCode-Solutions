class Solution {
    List<List<String>>res=new ArrayList<>();

    void sol(String s,int start,List<String>list){
        if(start==s.length()){
            res.add(new ArrayList<>(list));
            return;
        }
        for(int i=start;i<s.length();i++){
            String curr=s.substring(start,i+1);
            if(isPalindrom(curr)){
                list.add(curr);
                 sol(s,i+1,list);
            list.remove(list.size()-1);
            }
           
        }
    }
    boolean isPalindrom(String s){
        int i=0,j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j))return false;
            i++;
            j--;
        }
        return true;
    }
    public List<List<String>> partition(String s) {
        sol(s,0,new ArrayList<String>());
        return res;
    }
}