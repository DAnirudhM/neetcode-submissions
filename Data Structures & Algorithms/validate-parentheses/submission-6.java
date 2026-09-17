class Solution {
    public boolean isValid(String s) {
         Map<Character, Character> map = new HashMap<>();
        map.put('(', ')');
        map.put('[', ']');
        map.put('{', '}');

        Stack<Character> stack = new Stack<>();

        char[] input = s.toCharArray();
        for (int i = 0; i < input.length; i++) {
            if (map.containsKey(input[i])) {
                stack.push(input[i]);
            } else {
            
                if (!stack.isEmpty() && map.getOrDefault(stack.peek(), ' ').equals(input[i])) {
                    stack.pop();
                } else {
                    stack.push(input[i]);
                }
            }
        }
        return stack.isEmpty();
    }
}
