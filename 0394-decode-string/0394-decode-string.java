class Solution {
    public String decodeString(String s) {
        LinkedList<Character> l1 = new LinkedList<>();
        LinkedList<Integer> l2 = new LinkedList<>();

        int num = 0;

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            }
            else if (c == '[') {
                l2.push(num);
                num = 0;
                l1.push(c);
            }
            else if (c == ']') {
                StringBuilder temp = new StringBuilder();

                while (l1.peek() != '[')
                    temp.append(l1.pop());

                l1.pop();

                int count = l2.pop();

                for (int i = 0; i < count; i++)
                    for (int j = temp.length() - 1; j >= 0; j--)
                        l1.push(temp.charAt(j));
            }
            else {
                l1.push(c);
            }
        }

        StringBuilder ans = new StringBuilder();

        while (!l1.isEmpty())
            ans.append(l1.pop());

        return ans.reverse().toString();
    }
}