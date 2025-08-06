package org.example.walmartinterview;

public class MaxProfit {

    public static  int findMaxProfit(int arr  []){
         int maxProfit  =0;
         int minStock  = Integer.MAX_VALUE;

          for(int  i =0; i< arr.length; i++){
              if(minStock> arr[i]){
                  minStock = arr[i];
              }
               else{
                  maxProfit = Math.max(maxProfit, arr[i] - minStock); // s
              }
          }
           return  maxProfit;
    }

    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.println("Max Profit: " + findMaxProfit(prices));  // Output: 5
    }
}
