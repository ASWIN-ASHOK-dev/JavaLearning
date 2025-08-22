//DSA learning
package com.ak;
class Main{
    public static void main(String[] args){
        Array numbers = new Array(8);
        numbers.insert(3);
        numbers.insert(5);
        numbers.insert(10);
        numbers.RemoveAt(1);
        System.out.println(numbers.indexOf(5));
        numbers.print();
    }
}