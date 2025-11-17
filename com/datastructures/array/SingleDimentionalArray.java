package com.datastructures.array;

public class SingleDimentionalArray {

    int arrSd[] = null;
    public SingleDimentionalArray(int arrSize){
        System.out.println(":::::::::::::::::: singleD array started ::::::::::::::::::::::::::: ");
        arrSd = new int[arrSize];
        for(int i=0 ;i< arrSd.length ; i++){
            arrSd[i] = Integer.MIN_VALUE;
        }
    }

    public void insert(int location, int value){
        try{

            if(arrSd[location]== Integer.MIN_VALUE){  //O(1)  complexity
                arrSd[location]=value; // O(1)
                System.out.println("successfully inserted");  //O(1)
            }else{
                System.out.println("This cell is already occupied"); //O(1)
            }

        }catch (IndexOutOfBoundsException e){
            System.out.println("invalid index to access array"); //O(1)
        }
    }



    //traverse array

    //space complexity : O(1)
    public void traverseArray() {
        try {
            for( int i=0; i< arrSd.length; i++){  //O(N)
                System.out.print(arrSd[i]+" ");   //O(1)
            }
            System.out.println(" ");
        }catch (Exception e){
            System.out.println("Array No longer Exist");   //O(1)
        }
    }

    //search element in array

    //Time C : O(N)
    //Space C : O(1)
    public void searchInArray(int valueToSearch){
        for(int i=0; i< arrSd.length; i++){  //O(N)
            if(arrSd[i]== valueToSearch){ //O(1)
                System.out.println("value is found in the index of "+i); //O(1)
                return;
            }
        }
        System.out.println(valueToSearch+" is not found");//O(1)
    }


    //Time C : O(1)
    //Space C : O(1)
    public void deleteValue(int valueToDeleteIndex){
      try{
          arrSd[valueToDeleteIndex] = Integer.MIN_VALUE; //O(1)
          System.out.println("value has been deleted successfully  "); //O(1)
      }catch (Exception e){
          System.out.println(" valyue that is provided is not in the range of array");//O(1)
      }
    }

}
