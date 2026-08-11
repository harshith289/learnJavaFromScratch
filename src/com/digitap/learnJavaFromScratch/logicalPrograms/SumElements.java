package com.digitap.learnJavaFromScratch.logicalPrograms;

public class SumElements {
    public int sumOfInteger(int[] arr){
        int sum =0;
        for(int i=0;i<arr.length;i++){
            sum = sum+arr[i];
        }
        return sum;
    }

    public static void main(String[] args){
        SumElements se = new SumElements();
        int sum = se.sumOfInteger(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
        System.out.println("the sum of the elements is :"+sum);
    }
}
