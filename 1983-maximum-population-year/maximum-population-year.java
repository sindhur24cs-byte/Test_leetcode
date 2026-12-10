class Solution {
    public int maximumPopulation(int[][] logs) {
        int[] arr = new int[101];
        for(int[] log : logs){
            arr[log[0] - 1950]++;
            arr[log[1] - 1950]--;
        }
        int max = 0,count = 0,year = 1950;
        for(int i=0;i<101;i++){
            count+=arr[i];
            if(count>max){
                max = count;
                year = 1950 + i;
            }
        }
        return year;
        

        
        
    }
}