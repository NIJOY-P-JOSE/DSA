class Solution {
    public int compress(char[] chars) {
        int read = 0;
        int write = 0;

        while(read < chars.length){

            // Get the current character
            char current = chars[read];

            // Count consecutive occurrences
            int count = 0;

            while(read < chars.length && current == chars[read]){
                read++;
                count++;
            }

            // Write the character
            chars[write++] = current;

            // Write the count only if greater than 1
            if(count > 1){
                String num = String.valueOf(count);

                for(int i = 0; i < num.length(); i++){
                    chars[write++] = num.charAt(i);
                }
            }
        }

        // Return the compressed length
        return write;
    }
}
