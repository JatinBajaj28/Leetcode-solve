class Solution {
    public String multiply(String num1, String num2) {
       //just simulate the traditional nursery multiplication stroing result in an array then
       int n=num1.length();
       int m=num2.length();
       int res[]=new int [m+n];
       //traditional multiplication always right to left
       for(int i=n-1;i>=0;i--){
        for(int j=m-1;j>=0;j--){
            //two numbers of single digit  multiplication always between 0 to 99 once placed
            int mul=(num1.charAt(i)-'0')*(num2.charAt(j)-'0');
             int sum = mul + res[i + j + 1];

                res[i + j + 1] = sum % 10;
                res[i + j] += sum / 10;


        }
       }
        StringBuilder ans = new StringBuilder();

        for (int digit : res) {
            if (ans.length() == 0 && digit == 0)
                continue;

            ans.append(digit);
        }

        return ans.length() == 0 ? "0" : ans.toString();
}
}
