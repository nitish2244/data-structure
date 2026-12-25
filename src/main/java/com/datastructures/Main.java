package com.datastructures;

import com.datastructures.arrays.MyArray;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.printf("Hello and welcome! In this project, we will be exploring various data structures and algorithms in Java.%n");

        MyArray myArray = new MyArray(5);

        myArray.insert(0,10);
        myArray.insert(1,5);
        myArray.insert(2,15);
        myArray.insert(3,20);
        myArray.insert(4,25);

        System.out.println("After inserting elements are:");
        myArray.displayArrayElements();

        int index = 2;
        myArray.delete(index);
        System.out.println("After deleting element at index "+index+", elements are:");
        myArray.displayArrayElements();

        myArray.update(1, 50);
        System.out.println("After updating element at index 1, elements are:");
        myArray.displayArrayElements();

        myArray.search(15);

        int highestValue = myArray.highestValue();
        System.out.println("The highest value in the array is: " + highestValue);

        int lowestValue = myArray.lowestValue();
        System.out.println("The lowest value in the array is: " + lowestValue);
    }
}