import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

class Pancake {

    public static void main(String[] args){

        Pancake p = new Pancake();

        List<Integer> results = new ArrayList();

        int[] arr = {3, 2, 4, 1};
        System.out.println(Arrays.toString(arr));

        results = p.pancakeSort(arr);

        System.out.println(results.toString());
        
    }
 
    public List<Integer> pancakeSort(int[] arr) {

            // List of pancakes flipped
            List<Integer> pancakeFlips = new ArrayList();

            // this is the number of ints locked into the bottom of the array
            int endCount=0;

            // loop through the array[0..(arr.length - n)] looking for the max value (position k)
            for(int x=0; x<arr.length; x++){

                // find max value index
                int k = findMax(arr, arr.length-endCount);
                System.out.println("This is the maxIndex: " + k);
                pancakeFlips.add(k);

                // set spatula to pos and flip big pancake to top
                arr = reverse(arr, k+1);

                // flip big pancake to bottom
                arr = reverse(arr, arr.length-endCount);
                pancakeFlips.add(arr.length-endCount);
            
                //increment the end count
                endCount++;

            } // end for

        return pancakeFlips;

    } // end pancakeSort

    public int[] reverse(int[] arr, int endPos){

        System.out.println("Pre flip: " + Arrays.toString(arr));

        // flip the stack from k to arr.length - in place swap of ends
        for(int i=0; i<(endPos/2); i++){

            int temp = arr[i]; // grab the first value

            arr[i] = arr[endPos - 1 - i]; // put the last value into the first pos

            arr[endPos - 1 - i] = temp; // put the temp in the last pos

        }

        System.out.println("Post flip: " + Arrays.toString(arr));

        return arr;
    }

    public int findMax(int[] arr, int end){

        int maxValue = 0;
        int maxIndex = 0;

        for(int i=0; i<end; i++){

            if(arr[i]>maxValue){
                maxValue = arr[i];
                maxIndex = i;
            }

        }//end for

        System.out.println("This is maxValue: " + maxValue);
        return maxIndex;

    } // end findMax


}
