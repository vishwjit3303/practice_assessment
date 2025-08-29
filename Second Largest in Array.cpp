#include <iostream>
#include <vector>
#include <climits>
using namespace std;

int secondLargest(const vector<int>& arr) {
    int first = INT_MIN, second = INT_MIN;
    for (int x : arr) {
        if (x > first) {
            second = first;
            first = x;
        } else if (x > second && x < first) {
            second = x;
        }
    }
    return (second == INT_MIN) ? -1 : second; // handle duplicates/all equal
}

int main() {
    vector<int> arr1 = {10, 20, 4, 45, 99};
    vector<int> arr2 = {5, 5, 5};

    cout << "Second largest in arr1: " << secondLargest(arr1) << endl; // 45
    cout << "Second largest in arr2: " << secondLargest(arr2) << endl; // -1 (no second)
}

