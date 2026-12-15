class Solution {
    public int numRescueBoats(int[] people, int limit) {
Arrays.sort(people);
int count = 0;
int l = 0, r = people.length - 1;

while(l <= r){
    int ll = people[l], rr = people[r];
    if(l == r){
        count++;
        break;
    }

    if(ll + rr > limit) r--;
    else{
        l++;
        r--;
    }
    count++;
}

return count;
    }
}