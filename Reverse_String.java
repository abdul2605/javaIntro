import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Reverse_String {
    
    public static void main(String[] args) {
        
        String str = "Hello";
        
        //String reversedStr = reverseString(str);
        StringBuilder strB = new StringBuilder(str);

        strB.reverse();
        System.out.println("Original String: " + str);
        System.out.println("Reversed String: " + strB);

        StringBuffer stbBuffer = new StringBuffer(str);
        stbBuffer.reverse();
        System.out.println("Reversed String using StringBuffer: " + stbBuffer);

        // substring
        System.out.println("Substrings of the string: " + str);
        for(int i=0; i<str.length();i++){
            for(int j=i+1; j<=str.length();j++){
                System.out.println(str.substring(i, j));
            }
        }

        System.out.println("DUPLICATE CHARACTERS IN THE STRING: " + str );

        for(int i=0;i<str.length();i++){
            for(int j=i+1;j<str.length();j++){
                if(str.charAt(i) == str.charAt(j)){
                    System.out.println("########duplicate character: " + str.charAt(i));
                    break;
                }

            }

        }

        int[] total = {1,2,3,2,5};
        for(int i=0;i<total.length;i++){
            for(int j=i+1;j<total.length;j++){
                if(total[i] == total[j]){
                    System.out.println("########duplicate integer: " + total[i]);
                    break;
                }

            }

        }

        //Type casting
        //Converting a larger type to a smaller type requires a cast.
        double d = 10.5;
        int i = (int) d; // Explicit type casting
        System.out.println("Double value: " + d);
        System.out.println("Integer value after type casting: " + i);


        duplicate();
        testHashMap();

        
    }

    public static void duplicate(){

        int[] arrOne = new int[] {1, 2, 3, 4, 5, 2, 3};

        Set<Integer> uniqueNumbers = new HashSet<Integer>();
        Set<Integer> set = new HashSet<Integer>();

        for(int i=0;i<arrOne.length;i++){
            // if(uniqueNumbers.contains(arrOne[i])){
            //     set.add(arrOne[i]);
            // }else{
            //     uniqueNumbers.add(arrOne[i]);
            // }

          set.add(arrOne[i]);

        }
        System.out.println("Unique numbers: " + set);

        System.out.println("Unique numbers: " + set.size());


        
    }

    public static void testHashMap() {
       
        int[] arrOne= new int[] {1, 2, 3, 4, 5, 2, 3};
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

        for(int num:arrOne){
            if(map.containsKey(num)){
                map.put(num, map.get(num) + 1);
            }else{
                map.put(num, 1);
            }
        }
        for(Integer key: map.keySet()){
            if(map.get(key) > 1){
                System.out.println("Duplicate number: " + key + " Count: " + map.get(key));
            }
        }

        String str = "Hello World";
        HashMap<Character, Integer> charCountMap = new HashMap<Character, Integer>();
        for(char ch:str.toCharArray()){
            if(charCountMap.containsKey(ch)){
                charCountMap.put(ch, charCountMap.get(ch) + 1);
            }else{
                charCountMap.put(ch, 1);
            }
        }
        System.out.println("Duplicate charCountMap in the string: " + charCountMap);
        for(Character key: charCountMap.keySet()){
            if(charCountMap.get(key) > 1){
                System.out.println("Duplicate character: " + key + " Count: " + charCountMap.get(key));
            }
        }

    }

    // public static String reverseString(String str) {
    //     StringBuilder reversed = new StringBuilder(str);
    //     return reversed.reverse().toString();
    // }
}
