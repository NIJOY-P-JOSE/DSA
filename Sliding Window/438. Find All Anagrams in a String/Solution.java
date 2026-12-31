class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        
        int[] pFreq = new int[26];
        int[] window = new int[26];

        List<Integer> result = new ArrayList<>();

        int n = p.length();
        int m = s.length();
        if(n>m)
            return result;

        for(int i = 0; i<n; i++){
            pFreq[p.charAt(i) - 'a']++;
            window[s.charAt(i) - 'a']++;
        } 

        if(Arrays.equals(pFreq, window)){
            result.add(0);
        }

        for(int right = n; right<m; right++){
            window[s.charAt(right) - 'a']++;
            window[s.charAt(right-n) - 'a']--;

            if(Arrays.equals(pFreq, window)){
                result.add(right-n+1);
            }
        }
        return result;
    }
}
