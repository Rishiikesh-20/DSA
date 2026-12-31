class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        /*
        
            1 -> 3 
            2 -> 2
            3 -> 1

            k = 2

            so 1 ,2

            
        */

        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->(b[1]-a[1]));

        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            map.putIfAbsent(nums[i],0);
            map.put(nums[i],map.get(nums[i])+1);
        }

        for(Map.Entry<Integer,Integer> x:map.entrySet()){
            int num=x.getKey();
            int freq=x.getValue();

            pq.add(new int[]{num,freq});
        }
        int[] result=new int[k];
        for(int i=0;i<k;i++){
            int[] x=pq.poll();
            result[i]=x[0];
        }

        return result;


    }
}