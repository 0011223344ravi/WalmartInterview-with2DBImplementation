package org.example.walmartinterview;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;

public class WAPSecondHighestElement {
     public static int secondHighest(int arr  []){

         Queue<Integer> queue = new PriorityQueue<>();
         for(int i  =0; i< arr.length ; i++){
             while(queue.size()<=2){
                  queue.add(arr[i]);
              }

           queue.poll();
         }
         return queue.peek();

     }

    public static void main(String[] args) {
        int arr  [] = {6,7,8,9,1,2,3,5,3};
        int ans =secondHighest(arr);
        System.out.println(ans);

     }

}
