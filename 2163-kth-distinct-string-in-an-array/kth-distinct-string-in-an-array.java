class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer>map=new HashMap<>();

        for(String curr:arr){
            map.put(curr,map.getOrDefault(curr,0)+1);
        }
         for(int i=0;i<arr.length;i++){
            String curr=arr[i];
            if(k==1 && map.get(curr)==1){
                return arr[i];
            }
            if(map.get(curr)==1){
                k--;
            }
         }
         return "";
    }
}