class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)-> Integer.compare(a[0],b[0]));
        ArrayList<int[]> list =new ArrayList<>();
        for(int[] interval: intervals){
            if(list.size()==0 || list.get(list.size()-1)[1]<interval[0]){
                list.add(interval);
            }
            else{
                list.get(list.size()-1)[1]=Math.max(list.get(list.size()-1)[1], interval[1]);
            }
        }
        return list.toArray(new int[list.size()][]);
    }
}