class Solution {
public:
    int fib(int n) {
        int a = 0, b = 1, sum;

        if(n == 0){
            return 0;
        }
        for (int i=2;i<=n;i++){
            sum = a + b;
            a = b;
            b = sum;
        }
        return b;
    }
};