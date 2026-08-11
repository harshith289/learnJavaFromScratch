package com.digitap.learnJavaFromScratch.logicalPrograms;

public class SecondSmallestElement {

    public static int findSecondElement(int[] arr) {
        int min1 = 0, min2 = 0;
        if (arr[0] < arr[1]) {
            min1 = arr[0];
            min2 = arr[1];
        } else {
            min1 = arr[1];
            min2 = arr[0];
        }
        for (int i = 2; i < arr.length; i++) {
            if (arr[i] < min1) {
                min2 = min1;
                min1 = arr[i];
            } else if (arr[i] < min2) {
                min2 = arr[i];
            }
        }
        return min2;
    }

    public static void main(String[] args) {
        int[] arr = {10,1,3,5,7,1};
        int secondSmallest = findSecondElement(arr);
        System.out.println("the second smallest numbe is :"+secondSmallest);
    }
}
