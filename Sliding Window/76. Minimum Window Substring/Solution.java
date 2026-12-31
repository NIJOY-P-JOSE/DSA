class Solution {
    public String minWindow(String s, String t) {
        
        int start = 0;
        int left = 0;
        int right;
        int minL = Integer.MAX_VALUE;
        int required = t.length();
        int[] freq = new int[128];

        for(int i = 0; i < t.length(); i++)
            freq[t.charAt(i)]++;

        for(right = 0; right < s.length(); right++){
            char c = s.charAt(right);
            
            if(freq[c] > 0)
                required--;

            freq[c]--;

            while(required == 0){
                if(right - left + 1 < minL){
                    minL = right - left + 1;
                    start = left;
                }

                freq[s.charAt(left)]++;

                if(freq[s.charAt(left)] > 0)
                    required++;

                left++;
            }
        }

        if(minL == Integer.MAX_VALUE)
            return "";
        
        return s.substring(start, start + minL);
    }
}
