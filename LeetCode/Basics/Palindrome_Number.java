// Problem: Palindrome Number
// Platform: LeetCode
// Problem Number: 9
// Topic: Mathematics
// Difficulty: Easy
// Approach: Mathematical Reversal
// Time Complexity: O(log n)
// Space Complexity: O(1)
class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        
        int temp=x;
        int rev=0;
        while(temp>0){
            int d=temp % 10;
            rev=rev*10+d;
            temp=temp/10;
        }
        return rev == x;
        }
        
        
    }
