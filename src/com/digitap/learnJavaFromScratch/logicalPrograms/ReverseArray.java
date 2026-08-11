package com.digitap.learnJavaFromScratch.logicalPrograms;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ReverseArray {
    public static int[] reverseArray(int[] arr){
        int i=0,j=arr.length-1;
        while(i<j){
            int temp =arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] num = {1,2,3,4,5,6};
        int[] reverse = reverseArray(num);
        System.out.println("the reveresed array is"+ Arrays.toString(reverse));
    }
}
