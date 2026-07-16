public class PasswordValidator {

    static final int MIN_LEN = 8;
    static final int MAX_LEN = 20;

    static boolean validate(String pw) {
        // R1
        if (pw == null) {
            throw new IllegalArgumentException();
        }
        // R2
        if (pw.length() < MIN_LEN || pw.length() > MAX_LEN) {
            return false;
        }

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;

        for (int i = 0; i < pw.length(); i++) {
            char c = pw.charAt(i);

            if (Character.isUpperCase(c)) {
                hasUpper = true;//R3
            } else if (Character.isLowerCase(c)) {
                hasLower = true;//R4
            } else if (Character.isDigit(c)) {
                hasDigit = true;//R5
            } else if (c == ' ') {
                return false;//R6
            }
        }

        return hasUpper && hasLower && hasDigit;
    }
}
