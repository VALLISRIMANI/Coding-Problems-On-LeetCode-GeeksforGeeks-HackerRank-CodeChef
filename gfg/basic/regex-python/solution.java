class Solution {
    public boolean isValidPassword(String s) {
        // code here
        return s.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[$#@]).+$");
    }
}