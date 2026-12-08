class Solution {
public:
    bool checkPerfectNumber(int num) {
        if(num==1) return false;
        int i = 2;
        int sum = 1;
        while(i*i<=num){
            if(num%i==0){
                sum+=i;

                if(i!=num/i){
                sum+=num/i;
                }
            }
            i++;
        }
        if(sum==num){
            return true;
        }
        return false;
    }
};