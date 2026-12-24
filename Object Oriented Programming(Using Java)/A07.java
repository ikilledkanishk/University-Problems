//Problem Statement: 
//Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements. You must modify the array in-place without making a copy of the array.
//Test Case 1 :
//Input: 0, 1, 0, 3, 12
//Expected Output Array: 1, 3, 12, 0, 0
//Explanation: The relative order of 1, 3, and 12 stays exactly the same, and the two 0s are pushed to the rear.
//Test Case 2:
//Input: 4, 5, 1, 2
//Expected Output Array: 4, 5, 1, 2
//Explanation: No operations or shifting needed.
//Test Case 3:
//Input: 0, 0, 0
//Expected Output Array: 0, 0, 0

//Source Code: 

import java.util.Arrays;

public class MoveZeroes {
    public static void moveZeroes(int[] nums) {
        int insertPos = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[insertPos] = nums[i];
                insertPos++;
            }
        }

        while (insertPos < nums.length) {
            nums[insertPos] = 0;
            insertPos++;
        }
    }

    public static void main(String[] args) {
        int[] test1 = {0, 1, 0, 3, 12};
        int[] test2 = {4, 5, 1, 2};
        int[] test3 = {0, 0, 0};

        moveZeroes(test1);
        moveZeroes(test2);
        moveZeroes(test3);

        System.out.println(Arrays.toString(test1)); 
        System.out.println(Arrays.toString(test2)); 
        System.out.println(Arrays.toString(test3)); 
    }
}
