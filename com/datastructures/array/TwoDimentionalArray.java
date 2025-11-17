package com.datastructures.array;

public class TwoDimentionalArray {

    int arr[][] = null;
    public TwoDimentionalArray(int noOfRows, int noOfColumns){
        System.out.println(":::::::::::::::::: 2d array started ::::::::::::::::::::::::::: ");
        this.arr = new int[noOfRows][noOfColumns];
        for(int row=0 ;row< arr.length ; row++){
            for(int col=0 ;col< arr.length ; col++) {
                arr[row][col] = Integer.MIN_VALUE;
            }
        }
    }

    // Time complex : O(1)
    // SPace Complex : (1) 
    public void insertValueInArray(int row, int col, int value){
        try{

            if(arr[row][col]== Integer.MIN_VALUE){  //O(1)  complexity
                arr[row][col] = value; // O(1)
                System.out.println("successfully inserted");  //O(1)
            }else{
                System.out.println("This cell is already occupied"); //O(1)
            }

        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("invalid index to access array"); //O(1)
        }
    }

    // Time complex : O(1)
    // SPace Complex : (1)
    public void accessCell(int row, int col){
        System.out.println("\nAccessing Row#"+ row + ", col#"+ col); //O(1)
        try{
            System.out.println("Cell value is: "+arr[row][col]);  //O(1)
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("invalid index for 2D array"); //O(1)
        }
    }

    //traverse 2D array

    //space complexity : O(1)
    // Time complex : O(mn)
    //m=row , n=col
    public void traverseArray() {
        try {
            for( int row=0; row< arr.length; row++){  //O(m)
                for(int col=0; col< arr[0].length ; col++) { //O(n)
                    System.out.print(arr[row][col]+" ");   //O(1)
                }
                System.out.println("");  //O(1)
            }
        }catch (Exception e){
            System.out.println("Array No longer Exist");   //O(1)
        }
    }

    //search element in array

    //Time C : O(MN)
    //Space C : O(1)
    public void searchIn2DArray(int valueToSearch){
        for(int row=0; row< arr.length; row++){  //O(m)
            for(int col=0; col< arr[0].length; col++){  //O(n)
                if(arr[row][col] == valueToSearch) { //O(1)
                    System.out.println("value is found at row: " + row+" col: "+col); //O(1)
                    return;
                }
            }
        }
        System.out.println(valueToSearch+" is not found");//O(1)
    }


    //Time C : O(1)
    //Space C : O(1)
    public void deleteValue(int row, int col){
      try{
          System.out.println("successfully deleted: "+arr[row][col]); //O(1)
          arr[row][col] = Integer.MIN_VALUE; //O(1)
      }catch (ArrayIndexOutOfBoundsException e){
          System.out.println(" This index  is not in the range of array");//O(1)
      }
    }

}
