class Solution {
     List<String>list=new ArrayList<>();
     void res(int n,int open,String curr,int close){
        if(curr.length()==2*n){
            list.add(curr);
            return;
        }

        if(open<n){
              res(n,open+1,curr+"(",close);
        }
        if(close<open){
             res(n,open,curr+")",close+1);
        }
    }
    

    public List<String> generateParenthesis(int n) {
        int open=0;
        int close=0;

        res(n,1,"(",0);
        return list;
        



    }
}