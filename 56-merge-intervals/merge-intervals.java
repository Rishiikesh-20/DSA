class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
        ArrayList<int[]> list=new ArrayList<>();

        int inS=intervals[0][0];
        int inE=intervals[0][1];
        for(int i=1;i<intervals.length;i++){
            int start=intervals[i][0];
            int end=intervals[i][1];

            if(inE<start){
                list.add(new int[]{inS,inE});
                inS=start;
                inE=end;
            }else {
                inE=Math.max(inE,end);
            }
        }
        list.add(new int[]{inS,inE});
        int n=list.size();
        int[][] result=new int[n][2];

        for(int i=0;i<list.size();i++){
            result[i]=list.get(i);
        }
        return result;
    }
}