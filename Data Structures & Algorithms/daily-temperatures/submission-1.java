class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int [] result = new int[temperatures.length]; 
         for(int i = 0 ; i< temperatures.length-1 ; i++){
             int count = 1 ; 
              boolean  found = false; 
            for(int  j = i+1 ; j<temperatures.length ; j++){
              if(temperatures[i] >= temperatures[j]){
                count++; 
                
              }
              else{
                found = true; 
                break; 
              }
            }
            if(found)
            result[i] = count;
            else
            result[i] = 0 ;  
         }
         return result; 
    }
}
