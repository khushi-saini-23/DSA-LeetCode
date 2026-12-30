class Solution {
    public String kthDistinct(String[] arr, int k) {
        int count=1;
        Set<String> seen=new HashSet<>();
        Set<String> dup=new HashSet<>();
        for(String s:arr){
            if(!seen.add(s)){
                dup.add(s);
            }
        }
        for(String s:arr){
            if(!dup.contains(s)){
                if(count==k){
                    return s;
                }
                count++;
            }
        }
        return "";

    }
}