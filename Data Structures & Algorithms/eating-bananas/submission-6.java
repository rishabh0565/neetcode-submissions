class Solution {
    public int minEatingSpeed(int[] piles, int h) {
       int maxSpeed = Arrays.stream(piles).max().getAsInt();
       
        int res = maxSpeed; 
        int left = 1 ; int right = maxSpeed; 
       
         while(left<=right){
              int mid = left+(right-left)/2 ; 
              int speed = mid;
              double time = 0 ; 
               for(int i = 0 ; i < piles.length ; i++){
                  time+= Math.ceil ((double)  piles[i]/speed); 
               }
               if(time > h){
                   left = mid+1; 
               }
               else {
                 res =  Math.min(res , speed ); 
                 right =  mid-1;  
               }
         }
         return res; 
    }
}
