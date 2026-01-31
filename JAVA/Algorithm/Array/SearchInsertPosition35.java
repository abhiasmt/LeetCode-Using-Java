/*
Given a sorted array of distinct integers and a target value, return the index if the target is found. If not, return the index where it would be if it were inserted in order.
You must write an algorithm with O(log n) runtime complexity.


Example 1:
Input: nums = [1,3,5,6], target = 5
Output: 2

Example 2:
Input: nums = [1,3,5,6], target = 2
Output: 1

Example 3:
Input: nums = [1,3,5,6], target = 7
Output: 4


*/


import java.util.*;

public class SearchInsertPosition35 {

    public static void Solution(int A[],int n,int target){
        int start=0;
        int end=n-1;
        boolean found=false;
        int mid=0;

        for(int i=start;i<end;i++){
            mid=(start+end)/2;

            if(A[mid]==target){
                found=true;
                break;
            }else if(A[mid]<target){
                start = mid + 1;
            }else if(A[mid]>target){
                end=mid-1;
            }
        }
        if(found==true){
            System.err.println("Output : "+mid);
        }
        else{
            System.err.println("Output : "+start);
        }
    }
    public static void main(String[] args) {
        Scanner obj =new Scanner(System.in);

        System.out.println("Enter the size of array : ");
        int sz=obj.nextInt();

        int Arr[]=new int[sz];

        System.err.println("Enter the sorted array : ");
        for(int i=0;i<sz;i++){
            Arr[i]=obj.nextInt();
        }

        System.err.println("Enter the target");
        int target=obj.nextInt();

        Solution(Arr, sz, target);
    }
}



//--------------------LeetCode Solution--------------------//
//------------Function only--------------//

/* 
class Solution {
    public int searchInsert(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                return mid;
            } 
            else if (nums[mid] < target) {
                low = mid + 1;
            } 
            else {
                high = mid - 1;
            }
        }

        // low is the correct insert position
        return low;
    }
}

*/