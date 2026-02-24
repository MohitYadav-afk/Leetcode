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
