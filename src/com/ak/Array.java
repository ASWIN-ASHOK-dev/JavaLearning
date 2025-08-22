package com.ak;

import java.util.Arrays;

public class Array {
    private int length;
    private int lastpos = 0;
    private int[] items;
    Array(int length){
            this.length = length;
            items = new int[length];
    }
    Array()
    {
        items = new int[1];
    }
    void insert(int element){
        if (lastpos != length)
        {
            items[lastpos] = element;
        }
        else {
            length += 1;
            int[] extendedArray = new int[length];
            for (int i = 0; i < items.length; i++) {
                extendedArray[i] = items[i];
            }
            items = extendedArray;
            items[lastpos] = element;
        }
        lastpos += 1;
    }
    public int indexOf(int number){
        for (int i =0;i < length; i++){
            if(items[i] == number){
                return i;
            }
        }
        return -1;
    }
    public void RemoveAt(int indexpos) {
       int[] newArray = new int[length-1];
       boolean itemDeleted = false;
       for(int i=0; i <length; i++) {
           if (i == indexpos){
               itemDeleted = true;
               System.out.println(items[i]);
           }
           else {
               if(!itemDeleted) {
                   newArray[i]=items[i];
               }
               else{
                   newArray[i-1] = items[i];
               }
           }
       }
       length-=1;
       lastpos-=1;
       items = newArray;
    }
    void print() {
        System.out.println(Arrays.toString(items));
    }
}
