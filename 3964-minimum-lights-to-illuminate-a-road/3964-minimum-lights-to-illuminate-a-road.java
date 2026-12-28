class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;

        int r = -1;

        for(int i = 0; i < n; i++){

            int v = lights[i];

            if(v > 0){
                r = Math.max(r, i + v);
            }
            else if(i <= r){
                lights[i] = -1;
            }
        }

        int l = n;
        int gap = 0;
        int count = 0;

        for(int i = n - 1; i >= 0; i--){

            int v = lights[i];

            if(v > 0){
                l = Math.min(l, i - v);
            }

            if(v == 0 && i < l){
                gap++;
            }
            else{
                count += (gap + 2) / 3;
                gap = 0;
            }
        }

        return count + (gap + 2) / 3;
    }
}