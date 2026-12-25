package com.datastructures.arrays;

public class MyArray {
    private int[] arr;
    private int size;

    public MyArray(int capacity){
        arr = new int[capacity];
        size =0;
    }

    //Displaying the elements of the array
    public void displayArrayElements(){
        for(int i=0;i<size;i++){
            System.out.printf("Element at index %d: %d%n", i, arr[i]);
        }
    }

    //Inserting an element at a particular index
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

    //Deleting an element from a particular index
    public void delete(int index){

        if(index<0 || index>size){
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        for(int i = index; i<size-1; i++){

            arr[i] = arr[i+1];
        }
        size--;

    }

    //Updating an element at a particular index
    public void update(int index, int value){
        if(index<0 || index>size){
            throw new IllegalArgumentException("Index: " + index + ", Size: " + size);
        }
        arr[index] = value;
        System.out.println("Element at index "+index+", updated value: "+value);
    }

    //Searching for an element in the array
    public void search(int value){
        for(int i=0;i<size;i++){
            if(arr[i] == value){
                System.out.println("Element "+value+" found at index: "+i);
                return;
            }
        }
        System.out.println("Element "+value+" not found in the array.");
    }

    //Finding the highest value in the array
    public int highestValue(){

        if(size==0){
            return -1;
        }

        int highest = arr[0];
        for(int i =0; i<size; i++){
            if(arr[i]>highest){
                highest = arr[i];
            }
        }
        return highest;
    }

    public int lowestValue(){

        if(size==0){
            return -1;
        }

        int lowest = arr[0];
        for(int i =0; i<size; i++){
            if(arr[i]<lowest){
                lowest = arr[i];
            }
        }
        return lowest;
    }

}
