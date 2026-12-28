/**
 * Sort an array in place
 */

public class SortColors {
    

    public static void main(String[] args){

        int[] colorArray = {1, 2, 2, 1, 0, 0, 2};

        SortColors sc = new SortColors();

        colorArray = sc.sort(colorArray);

        for(int color:colorArray)
            System.out.println(color + " ");

    }

    public int[] sort(int[] colorArray){

        for(int i=0; i<colorArray.length; i++){ // number of full passes through the array

            for(int j=0; j<colorArray.length-i-1; j++){ // for each full pass, bubble the largest number to the "end" ( which is the last largest number)

                if(colorArray[j]>colorArray[j+1]){
                    
                    int temp = colorArray[j+1];
                    colorArray[j+1] = colorArray[j];
                    colorArray[j] = temp;

                }
            }
        }
        return colorArray;
    }
}
