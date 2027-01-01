class Solution {
    public boolean wordPattern(String pattren, String s) {
        
        Map<Character,String>mp1=new HashMap<>();
        Map<String,Character>mp2=new HashMap<>();
        int prev=0;
        String[] words = s.split(" ");
        if (pattren.length() != words.length) {
    return false;
}
        for(int i=0;i<words.length;i++){
            if(mp1.containsKey(pattren.charAt(i))){
                if(!mp1.get(pattren.charAt(i)).equals(words[i])){
                    return false;

                }
            }
            else{
                mp1.put(pattren.charAt(i),words[i]);
            }
           if(mp2.containsKey(words[i])){
                if(mp2.get(words[i])!=(pattren.charAt(i))){
                    return false;

                }
            }
            else{
                mp2.put(words[i],pattren.charAt(i));
            }
        }
        return true; 
    }
}