public class IsPrefixInWords {
    
    // 1961 LeetCode

    public static void main(String[] args){

        // String s = "iloveleetcode";
        String s = "a";

        // String words[] = {"i","love","leetcode","apples"};
        // String words[] = {"apples","i","love","leetcode"};
        String words[] = {"aa","aaaa","banana"};

        IsPrefixInWords ipiw = new IsPrefixInWords();
        System.out.println("Here is the result: " + ipiw.isPrefixString(s, words));
        
    }

    public boolean isPrefixString(String s, String[] words) {
        
        // set a counter to zero
        int count1 = 0;
        int count2 = 0;

        // loop through each word in words
        for(int x = 0; x<words.length; x++){

            count2 = count1 + words[x].length();

            // check to make sure the prefix is as long as the first word
            if(s.length() >= count2){

                // if the word doesn't equal the prefix substring
                if(!words[x].equals(s.substring(count1, count2))){

                    System.out.println("count1: " + count1);
                    System.out.println("count2: " + count2);
                    System.out.println("words[x]: " + words[x]);
                    System.out.println("s.substring(count1, count2): " + s.substring(count1, count2));

                    return false;
                }
            }

            // if we've reached the end of the prefix, then return true
            if(count2 == s.length()){
                return true;
            }
            
            count1 = count2;
                
        } // end for

        return true;
   
    } // end method
} // end class
