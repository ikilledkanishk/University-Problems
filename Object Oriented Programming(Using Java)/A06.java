//Problem Statement: 
//Write a Java program to identify duplicate values in an array.
//Test Case1:
//Input: {5, 3, 8, 5, 2, 8, 1}
//Output: Duplicates: 5 8
//Test Case2:
//Input: {3, 3, 8, 5, 2, 8, 3,8}
//Output: Duplicates: 3 8
//** Don’t use Arrays.sort(numbers) method or HashSet **

//Source Code: 

public class FindDuplicates {
    public static void printDuplicates(int[] arr) {
        boolean[] visited = new boolean[arr.length];

        System.out.print("Duplicates: ");
        for (int i = 0; i < arr.length; i++) {
            if (visited[i]) {
                continue;
            }

            boolean isDuplicate = false;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    visited[j] = true;
                    isDuplicate = true;
                }
            }

            if (isDuplicate) {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] test1 = {5, 3, 8, 5, 2, 8, 1};
        int[] test2 = {3, 3, 8, 5, 2, 8, 3, 8};

        printDuplicates(test1); 
        printDuplicates(test2); 
    }
}
