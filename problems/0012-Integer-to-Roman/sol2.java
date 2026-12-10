// ==========================================================
// 12. Integer to Roman
// Difficulty : Medium
// Language   : Java
// Solution   : #2
// Runtime    : 7 ms (Beats 54%)
// Memory     : 45.5 MB (Beats 93%)
// Link       : https://leetcode.com/problems/integer-to-roman/
// ==========================================================

class Solution {
    public String intToRoman(int num) {
        int [] val = {1000 ,900 , 500 , 400 , 100 , 90 , 50 , 40 , 10 ,9 , 5 , 4 ,1};
        String [] str = {"M" , "CM" , "D" ,"CD" , "C" , "XC" ,"L" ,"XL" , "X" , "IX" , "V" , "IV" , "I"};

        StringBuilder s = new StringBuilder();
        for(int i=0;i<13;i++){
            int times = num/val[i];

            while(times-- > 0){
                s.append(str[i]);
            }

            num = num%val[i];
        }
        return s.toString();
    }
}