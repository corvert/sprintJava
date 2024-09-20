package sprint;

public class ParenthesesBalanceChecker {

    public boolean isBalanced(String str) {
        if (str == null) {
            return false;
        }

        return checkBalance(str, 0, 0);
    }

    private boolean checkBalance(String str, int index, int balance) {
        if (index == str.length()) {
            return balance == 0;
        }
        char charAtIndex = str.charAt(index);
        System.out.println(index);
        if (charAtIndex == '(') {

            balance++;
        } else if (charAtIndex == ')') {
            balance--;
        }
        if (balance < 0) {
            return false;
        }
        return checkBalance(str, index + 1, balance);
    }

}
