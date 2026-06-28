package Seperate;

import java.util.*;



public class EvenOdd {
    public static void otherMeth(){
        int a[] = {1,2,3,4};
        int temp = 0;
        int s=0;
        int e = a.length - 1;
        while(s<e){
           while(a[s]%2==0 && s<e){
               s++;
           }
           while(a[e]%2!=0 && s<e){
               e--;
           }
           temp=a[s];
           a[s]=a[e];
           a[e]=temp;
        }
        System.out.println("jello "+Arrays.toString(a));
    }

    public static void main(String[] args) {
        int a[] = {1,2,3,4};
        int temp = 0;
        for (int i = 0, j = 1; i< a.length && j<a.length && j>i; j++) {
            if (a[i] % 2 == 0) {
                i++;
            }
            if (a[j] % 2 == 0) {
                temp=a[i];
                a[i] = a[j];
                a[j]=temp;

            }


        }
        System.out.println(Arrays.toString(a));
        otherMeth();
    }
}
