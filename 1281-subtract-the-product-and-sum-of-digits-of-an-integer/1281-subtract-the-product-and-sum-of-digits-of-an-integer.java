class Solution {
    public int subtractProductAndSum(int n) {
        return getProduct(n) - getSum(n);
    }

    private int getProduct(int n) {
        // Base case: when n reduces to a single digit, return it
        if (n < 10) {
            return n;
        }
        return (n % 10) * getProduct(n / 10);
    }

    private int getSum(int n) {
        // Base case: when n reduces to a single digit, return it
        if (n < 10) {
            return n;
        }
        return (n % 10) + getSum(n / 10);
    }
}
