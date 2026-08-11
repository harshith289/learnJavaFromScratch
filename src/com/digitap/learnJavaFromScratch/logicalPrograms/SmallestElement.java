package com.digitap.learnJavaFromScratch.logicalPrograms;

public class SmallestElement {

    public int findSmallestElement(int[] arr){
        int min = arr[0];
        for(int i =0; i< arr.length ;i++){
            min = arr[i]<min ? arr[i] : min;
        }
        return min;
    }

    public static void main(String[] args){
        SmallestElement small = new SmallestElement();
        int[] arr = {5,34,23,34,6,42,24,8,1,};
        int smallNumber = small.findSmallestElement(arr);
        System.out.println("the smallest number in the array is :"+smallNumber);
    }

}
