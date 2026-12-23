package com.datastructures.arrays;

public class MyArray {
    private int[] arr;
    private int size;

    public MyArray(int capacity){
        arr = new int[capacity];
        size =0;
    }

    public void displayArrayElements(){
        for(int i=0;i<size;i++){
            System.out.printf("Element at index %d: %d%n", i, arr[i]);
        }
    }

    public void insert(int index, int value){

        if(size == arr.length){
            throw new IllegalArgumentException("Array is full. Cannot insert new element.");
        }

        if(index<0 || index>size){
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        for(int i = size-1; i>= index; i--){
            arr[i+1] = arr[i];
        }
        arr[index] = value;
        size++;
    }

    public void delete(int index){

        if(index<0 || index>size){
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        for(int i = index; i<size-1; i++){

            arr[i] = arr[i+1];
        }
        size--;

    }

}
