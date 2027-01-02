class Solution {
    public boolean isPrime(int n){
        boolean flag = true;
        if (n <= 1) {
            flag = false;
        } else {
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    flag = false;
                    break;
                }
            }
        }
        return flag;
    }
    public List<Integer> maxPrimes(int n, int s) {
        int sum = 0;
        List<Integer>ls = new ArrayList<>();
        for(int i=2; i<=n; i++){
            if(isPrime(i) && sum+i<=s){
                sum += i;
                ls.add(i);
            }else if(isPrime(i)){
                return ls;
            }else{
                continue;
            }
        }
        return ls;
    }
}