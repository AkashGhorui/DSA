class Solution {
    public int findLeastNumOfUniqueInts(int[] arr, int k) {
     Map<Integer,Integer>used=new HashMap<>();
     for(int ch:arr){
        if(!used.containsKey(ch)){
            used.put(ch,1);
        }
        else{
            int c=used.get(ch);
            c++;
            used.put(ch,c);
        }
     }  
      ArrayList<Integer> freq=new ArrayList<>(used.values());
      Collections.sort(freq);

      int distinct=freq.size();

      for(int f:freq){
        if(k>=f){
            k=k-f;
            distinct--;
        }
        else{
            break;
        }
      }

      return distinct;
      
    }
}