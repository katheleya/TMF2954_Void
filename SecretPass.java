public class SecretPass{

    private String inString;
    private int stringLen;
    private String outString;
    private final String TABLE = "abcdefghij0123456789klmnopqrst !@#$%uvwxyz<>?^&*;:"; // Table 1: Character shift

    public SecretPass(){
        this("");
    }

    public SecretPass(String inString){
        this.inString = inString;
        this.stringLen = 0;
        this.outString = "";
    }

    //counting the length of the string, but without counting the spaces
    public int getStringLen(String inString){
        int count = 0;
        for (int i = 0; i < inString.length(); i++) {
            if (inString.charAt(i) != ' ') { //checking if the character is not a space, if it is not a space then increase the count by 1
                count++;
            }
        }
        this.stringLen = count; //save the length of the string to the class variable stringLen
        return count;
    }

    public String shiftChar(String inString, int stringLen) {
        String shifted = ""; // created an empty string to hold the shifted characters
        for (int i = 0; i < inString.length(); i++) {
            char currentChar = inString.charAt(i);
            int oldIndex = TABLE.indexOf(currentChar);
            if (oldIndex != -1) {
                int newIndex = (oldIndex + stringLen) % TABLE.length();
                shifted += TABLE.charAt(newIndex);
            }
        }

        //shifted string is reversed and stored in the outString variable
        this.outString = reversedString(shifted);
        return this.outString;
    }

    // Check that input contains only lowercase letters, digits, or spaces
    public Boolean checkStringValidity(String inString){
        if (inString == null || inString.isEmpty()) {
            return false;
        }

        for (int i = 0; i < inString.length(); i++) {
            char ch = inString.charAt(i);
            boolean isValid = (ch >= 'a' && ch <= 'z')
                    || (ch >= '0' && ch <= '9')
                    || ch == ' ';

            if (!isValid) {
                return false;
            }
        }

        return true;
    }

    // Reverse the shifted string
    public String reversedString(String inString) {
        if (inString == null) {
            return null;
        }

        return new StringBuilder(inString).reverse().toString();
    }
}