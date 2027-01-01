class Solution {
    public int compress(char[] chars) {
        int k=0;
        int i=0;
        while(i<chars.length){
            int start=i;
            while(i<chars.length &&chars[i]==chars[start]){
                i++;
            }
            int count=i-start;
            chars[k++]=chars[start];
            
            if(count>1){
                String s=Integer.toString(count);
 for(char c:s.toCharArray()){
                    chars[k++]=c;
                }
            }
        }

                      return k;
        }
        
    }
