class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()) {
            return false;
        }

        HashMap<Character,Integer> map_1 = new HashMap<>();
        //HashMap<String,Integer> map_1 = new HashMap<>();

        for(int i=0; i<s.toCharArray().length;i++){
            char f = s.charAt(i);
            map_1.put(f,map_1.getOrDefault(f,0)+1);
        }

        for(int j=0; j<t.length(); j++){
            char c = t.charAt(j);

            if(map_1.containsKey(c) == false){
                return false;
            }

            map_1.put(c,map_1.get(c)-1);

            if(map_1.get(c)==0){
                map_1.remove(c);
            }

        }
        return map_1.isEmpty();
    }
}
