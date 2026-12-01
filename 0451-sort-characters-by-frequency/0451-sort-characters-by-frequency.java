class Solution {
    public String frequencySort(String s) {
        int[] freq=new int[128];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)]++;
        }
        Integer asciiarr[]=new Integer[s.length()];
       for(int i=0;i<s.length();i++){
            asciiarr[i]=(int)s.charAt(i);

       }
       Arrays.sort(asciiarr,(a,b)->{
       if(freq[b]!=freq[a]){
        return freq[b]-freq[a];
       }
       return a-b;
       });
       char [] chararr=new char[asciiarr.length];
       for(int i=0;i<asciiarr.length;i++){
        chararr[i]=(char)(int)asciiarr[i];
       }
       String finalword=new String(chararr);
       return finalword;
    }
}