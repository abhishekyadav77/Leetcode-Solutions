class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (stack.length() > 0) {
                char last = stack.charAt(stack.length() - 1);
                int diff = Math.abs(c - last);

                if (diff == 1 || diff == 25) {
                    stack.deleteCharAt(stack.length() - 1);
                    continue;
                }
            }

            stack.append(c);
        }

        return stack.toString();
    }
}