class Solution {
    public boolean isAnagram(String s, String t) {

        HashMap<Character, Integer> s_freq=new HashMap<>();
        for ( char letter :s.toCharArray() ){
            s_freq.put(letter,s_freq.getOrDefault(letter,0)+1);
        }
        HashMap<Character, Integer> t_freq=new HashMap<>();
        for ( char letter :t.toCharArray() ){
            t_freq.put(letter,t_freq.getOrDefault(letter,0)+1);
        }
        if(s_freq.equals(t_freq)){
            return true;
        }else{
            return false;
        }

    } 
}
