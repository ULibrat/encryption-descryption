import java.util.Scanner;

public class Main {

    public static boolean isUpper(char c) {
        return c >= 'A' && c <= 'Z';
    }

    public static boolean isLower(char c) {
        return c >= 'a' && c <= 'z';
    }

    public static boolean isLetter(char c) {
        return isUpper(c) || isLower(c);
    }

    public static int letterIndex(char c) {
        if (isUpper(c)) {
            return c - 'A';
        }
        return c - 'a';
    }

    public static int normalizeShift(int shift) {
        return ((shift % 26) + 26) % 26;
    }

    public static char shiftChar(char c, int shift) {
        shift = normalizeShift(shift);
        if (isUpper(c)) {
            return (char) ('A' + (c - 'A' + shift) % 26);
        }
        if (isLower(c)) {
            return (char) ('a' + (c - 'a' + shift) % 26);
        }
        return c;
    }

    public static String caesarEncrypt(String text, int key) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            result += shiftChar(text.charAt(i), key);
        }
        return result;
    }

    public static String caesarDecrypt(String text, int key) {
        return caesarEncrypt(text, -key);
    }

    public static String cleanKey(String key) {
        String result = "";
        for (int i = 0; i < key.length(); i++) {
            char c = key.charAt(i);
            if (isLetter(c)) {
                result += c;
            }
        }
        return result;
    }

    public static String vigenere(String text, String key, boolean encrypt) {
        String result = "";
        int keyPos = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (isLetter(c)) {
                int shift = letterIndex(key.charAt(keyPos % key.length()));
                if (!encrypt) {
                    shift = -shift;
                }
                result += shiftChar(c, shift);
                keyPos++;
            } else {
                result += c;
            }
        }
        return result;
    }

    public static String vigenereEncrypt(String text, String key) {
        return vigenere(text, key, true);
    }

    public static String vigenereDecrypt(String text, String key) {
        return vigenere(text, key, false);
    }

    // ======================================================
    // 5. INPUT VALIDATION
    // ======================================================

    // Checks that the string is an integer like "5" or "-12"
    public static boolean isNumber(String s) {
        if (s.length() == 0 || s.length() > 9) {
            return false;
        }
        int start = 0;
        if (s.charAt(0) == '-') {
            start = 1;
            if (s.length() == 1) {
                return false;
            }
        }
        for (int i = start; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    // ======================================================
    // 6. USER INTERFACE
    // ======================================================

    public static void printMenu() {
        System.out.println();
        System.out.println("=== String Encryption/Decryption ===");
        System.out.println("1. Caesar cipher");
        System.out.println("2. Vigenere cipher");
        System.out.println("0. Exit");
        System.out.print("Choose algorithm: ");
    }

    // Asks for the mode. Returns 1 (encrypt), 2 (decrypt) or 0 (wrong input)
    public static int readMode(Scanner in) {
        System.out.print("Mode (1 - encrypt, 2 - decrypt): ");
        String line = in.nextLine().trim();
        if (line.equals("1")) {
            return 1;
        }
        if (line.equals("2")) {
            return 2;
        }
        return 0;
    }

    // Full scenario for the Caesar cipher
    public static void runCaesar(Scanner in, int mode) {
        System.out.print("Enter text: ");
        String text = in.nextLine();

        System.out.print("Enter key (integer): ");
        String keyLine = in.nextLine().trim();
        if (!isNumber(keyLine)) {
            System.out.println("Error: key must be an integer.");
            return;
        }
        int key = Integer.parseInt(keyLine);

        String result;
        if (mode == 1) {
            result = caesarEncrypt(text, key);
        } else {
            result = caesarDecrypt(text, key);
        }
        System.out.println("Result: " + result);
    }

    // Full scenario for the Vigenere cipher
    public static void runVigenere(Scanner in, int mode) {
        System.out.print("Enter text: ");
        String text = in.nextLine();

        System.out.print("Enter key (word): ");
        String key = cleanKey(in.nextLine());
        if (key.length() == 0) {
            System.out.println("Error: key must contain at least one letter.");
            return;
        }

        String result;
        if (mode == 1) {
            result = vigenereEncrypt(text, key);
        } else {
            result = vigenereDecrypt(text, key);
        }
        System.out.println("Result: " + result);
    }

    // ======================================================
    // 7. MAIN
    // ======================================================

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        while (true) {
            printMenu();
            if (!in.hasNextLine()) {
                break; // input ended
            }
            String choice = in.nextLine().trim();

            if (choice.equals("0")) {
                System.out.println("Goodbye!");
                break;
            }
            if (!choice.equals("1") && !choice.equals("2")) {
                System.out.println("Invalid choice. Try again.");
                continue;
            }

            int mode = readMode(in);
            if (mode == 0) {
                System.out.println("Invalid mode. Try again.");
                continue;
            }

            if (choice.equals("1")) {
                runCaesar(in, mode);
            } else {
                runVigenere(in, mode);
            }
        }
    }
}
