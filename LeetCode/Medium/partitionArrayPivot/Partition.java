import java.util.ArrayList;
import java.util.List;

class Partition {


    public static void main(String[] args){

        Partition p = new Partition();

        int[] nums = {9,12,5,10,14,3,10}; 
        int pivot = 10;

        int[] result;

        result = p.pivotArray(nums, pivot);

        System.out.println(result);

    }

    public int[] pivotArray(int[] nums, int pivot) {
        
        
        // create 3 ArrayLists
        List list1 = new ArrayList();
        List list2 = new ArrayList();
        List list3 = new ArrayList();

        // create the returning array;
        int[] returnArray = new int[nums.length];
        
        for (int x=0; x<nums.length; x++) {

            // check if less than
            if (nums[x] < pivot) {

                // put it in the first ArrayList
                list1.add( Integer.valueOf(x));

            } // check if equal to
            if (nums[x] == pivot) {

                // put it in the second ArrayList
                list2.add( Integer.valueOf(x));

            } // check if greater than
            if (nums[x] > pivot){

                // put it in the third ArrayList
                list3.add( Integer.valueOf(x));

            }
        } // end for

        // combine the ArrayLists
        list1.addAll(list2);
        list1.addAll(list3);

        // convert the ArrayList to an array and return it
        returnArray = list1.stream().mapToInt(Integer::intValue).toArray();

        return returnArray;
    }
}