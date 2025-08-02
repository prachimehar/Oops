package Arrays;

public class trappingRainWater {
    public static void main(String[] args) {
        int[] arr = {0,1,0,2,1,0,1,3,2,1,2,1};
        int totalWater = 0;
        int n = arr.length;
        int l = 0,r = n-1;
        int lMax =0, rMax = 0;
        while(l < r){
            if(arr[l] > lMax) {
                lMax = Math.max(lMax, arr[l]);
            }
            if(arr[r] > rMax) {
                rMax = Math.max(rMax, arr[r]);
            }
            if(lMax < rMax) {
                totalWater += lMax - arr[l];
                l++;
            }
            else{
                totalWater += rMax - arr[r];
                r--;
            }

        }
        System.out.println(totalWater);
    }
}
