// You are using Java

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
class MinimumSubstring{
    public static String minWindow(String s,String t){
        if(t.isEmpty()){
            return "";
        }
        Map<Character,Integer>tCounts=new HashMap<>();
        for(char c:t.toCharArray()){
            tCounts.put(c,tCounts.getOrDefault(c,0)+1);
        }
        int required=tCounts.size();
        int found=0;
        int left=0;
        int minLength=Integer.MAX_VALUE;
        int minStart=0;
        Map<Character,Integer>windowCounts=new HashMap<>();
        for(int right=0;right<s.length();right++){
            char c=s.charAt(right);
            windowCounts.put(c,windowCounts.getOrDefault(c,0)+1);
            if(tCounts.containsKey(c)&&windowCounts.get(c).equals(tCounts.get(c))){
                found++;
            }
            while(found==required){
                if(right-left+1<minLength){
                    minLength=right-left+1;
                    minStart=left;
                }
                char leftChar=s.charAt(left);
                windowCounts.put(leftChar,windowCounts.get(leftChar)-1);
                if(tCounts.containsKey(leftChar)&&windowCounts.get(leftChar)<tCounts.get(leftChar)){
                    found--;
                    
                }
                left++;
            }
        }
        if(minLength==Integer.MAX_VALUE){
            return "";
        }
        else{
            return s.substring(minStart,minStart+minLength);
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String t=sc.nextLine();
        String result=minWindow(s,t);
        System.out.println(result);
    }
}