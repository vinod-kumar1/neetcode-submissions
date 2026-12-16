class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
       int len = speed.length;
        double[][] temp = new double[len][3];
    
for(int i = 0; i < len ; i++) temp[i] = new double[] {position[i] , speed[i], (double) (target - position[i] ) / (double) speed[i]};
Arrays.sort(temp , (a, b) -> Double.compare(a[0] , b[0]));

int fl = 1;
double time = temp[len-1][2];

for(int i = len - 2; i>=0 ; i--){
    double cur = temp[i][2];
    if(cur > time) {
        fl++;
    time = cur;
}

}

return fl;
    }
}
