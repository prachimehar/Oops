package Oops;

import java.util.Arrays;

public class ArrayList {
    public static class Arraylist{
        int[] arr = new int[2];
        int i = 0;
        int size = 0;
        public void add(int elem){
            if(size == arr.length){
                int[] brr = Arrays.copyOf(arr,arr.length*2);
                arr = brr;
            }
            arr[i] = elem;
            i++;
            size++;
        }
        public void set(int i,int n){
            arr[i] = n;
        }

    }
    public static void main(String[] args) {
        Arraylist arr = new Arraylist();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(4);
        arr.set(1,6);
        System.out.println(arr);
    }
}
