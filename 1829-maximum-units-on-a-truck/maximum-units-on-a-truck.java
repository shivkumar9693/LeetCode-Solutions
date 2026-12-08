class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes,(a,b)->Integer.compare(b[1],a[1]));

        int unit=0;

        for(int[] curr:boxTypes){

            int NumOfBox=curr[0];
            int NumOfUnit=curr[1];
             if(truckSize<=0){
                break;
             }
            if(NumOfBox>truckSize){
                unit += (truckSize * NumOfUnit);
                 break;
            }
            else{
                unit+= NumOfBox * NumOfUnit;
            }
            truckSize -= NumOfBox;
           
        }
        return unit;
    }
}