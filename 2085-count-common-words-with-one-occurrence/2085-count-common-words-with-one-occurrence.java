class Solution {
    public int countWords(String[] words1, String[] words2) {
        Set<String> seen1=new HashSet<>();
        Set<String> dup1=new HashSet<>();
        for(String s:words1){
            if(!seen1.add(s)){
                dup1.add(s);
            }
        }
        Set<String> seen2=new HashSet<>();
        Set<String> dup2=new HashSet<>();
        for(String s:words2){
            if(!seen2.add(s)){
                dup2.add(s);
            }
        }
        int count=0;
        for(String s: seen1){
            if(!dup1.contains(s) && seen2.contains(s) && !dup2.contains(s)){
                count++;
            } 
        }
        return count;
    }
}