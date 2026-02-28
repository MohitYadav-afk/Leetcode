Leetcode 
  class Solution {
public:
    //Time Complexity --> O(n * 3^n)
    void minPath(vector<vector<int>>& arr, int row, int col, int store[], int sum) {
        if(row == arr.size()) {
            store[0] = min(store[0], sum);
            return;
        }
        if(col < 0 || col >= arr[0].size()) {
            return;
        }
        sum += arr[row][col];
        minPath(arr, row + 1, col, store, sum);
        minPath(arr, row + 1, col + 1, store, sum);
        minPath(arr, row + 1, col - 1, store, sum);
    }
    int minFallingPathSum(vector<vector<int>>& matrix) {
        int store[1];
        store[0] = INT_MAX;
        for(int col = 0; col < matrix[0].size(); col++) {
            minPath(matrix, 0, col, store, 0);
        }
        return store[0];
    }
};

Optimal : 
  *Tabulation
  class Solution {
public:
    //Time Complexity --> O(n * m)
    int minFallingPathSum(vector<vector<int>>& matrix) {
        int m = matrix.size();
        int n = matrix[0].size();
        vector<vector<int>> dp(m, vector<int>(n, 0));
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(i == 0) dp[i][j] = matrix[i][j];
                else if(j == 0) dp[i][j] = matrix[i][j] + min(dp[i - 1][j], dp[i - 1][j + 1]);
                else if(j == n - 1) dp[i][j] = matrix[i][j] + min(dp[i - 1][j], dp[i - 1][j - 1]);
                else dp[i][j] = matrix[i][j] + min(dp[i - 1][j], min(dp[i - 1][j - 1], dp[i - 1][j + 1]));
            }
        }
        int minOfAll = INT_MAX;
        for(int i = 0; i < n; i++) {
            minOfAll = min(minOfAll, dp[m - 1][i]);
        }
        return minOfAll;
    }
};
