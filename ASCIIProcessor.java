import java.util.Scanner;

public class ASCIIProcessor {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        System.out.println("ENTER A SENTENCE:");
        String text = in.nextLine();

        System.out.println("---------------------------DISPLAYING ASCII VALUES-------------------------");

        //Display the character and its ASCII code
        for(int i=0;i<text.length();i++){
            char ch = text.charAt(i);
            int ascii = (int)ch;

            System.out.println("The ASCII VALUE OF "+ch+" IS "+ascii);
        }

        System.out.println("---------------------------DISPLAYING LIST OF CASES-------------------------");

        //to determine if it is upper /lower/special/or character
        for(int i=0;i<text.length();i++){
            char cha = text.charAt(i);
            if (cha >= '0' && cha <='9' ){
                System.out.println(cha+" IS A NUMBER OR DIGIT");
            }
            else if (cha >= 'A' && cha <= 'Z'){
                System.out.println(cha+" IS A UPPERCASE CHARACTER");

            }
            else if (cha >= 'a' && cha <= 'z'){
                System.out.println(cha+" IS A LOWERCASE CHARACTER");

            }
            else {
                System.out.println(cha+" IS A SPECIAL CHARACTER");

            }
        }

        //dispay letter upper and lower value
        System.out.println("--------------------------- DISPLAYING LIST OF CASES-1 -------------------------");

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isLetter(ch)){
                char upper = Character.toUpperCase(ch);
                char lower = Character.toLowerCase(ch);

                System.out.println("CHARACTER: " + ch);
                System.out.println("UPPERCASE: " + upper + " (" + (int) upper + ")");
                System.out.println("LOWERCASE: " + lower + " (" + (int) lower + ")");
                System.out.println("DIFFERENCE: " + ((int) lower - (int) upper));
                System.out.println();
            } 

            else {
                System.out.println("CHARACTER: " + ch);
                System.out.println("SPECIAL CHARACTER ASCII: " + (int) ch);
                System.out.println();
            }
        }
        //Caesar Cipher

        System.out.println("--------------------------- CAESAR CIPHER -------------------------");
        System.out.print("Enter shift value: ");
        int shift = in.nextInt();
        String ciphered = caesarCipher(text, shift);
        System.out.println("Original: " + text);
        System.out.println("Ciphered: " + ciphered);

        System.out.println("--------------------------- ASCII TABLE (65-90) -------------------------");
        displayASCIITable(65, 90);

        System.out.println("\n--------------------------- STRING TO ASCII ARRAY -------------------------");
        int[] asciiArr = stringToASCII(text);
        for (int val : asciiArr) {
            System.out.print(val + " ");
        }
        System.out.println();

        System.out.println("--------------------------- ASCII ARRAY TO STRING -------------------------");
        System.out.println(asciiToString(asciiArr));

        // 7. ASCII Art

        System.out.println("--------------------------- ASCII ART -------------------------");
        System.out.print("Enter a character for ASCII Art: ");
        char artChar = in.next().charAt(0);
        asciiArt(artChar, 5); 

        in.close();
    }

    public static char toggleCase(char ch) {
        if (ch >= 'A' && ch <= 'Z') return (char)(ch + 32);
        else if (ch >= 'a' && ch <= 'z') return (char)(ch - 32);
        else return ch;
    }

    // Caesar Cipher

    public static String caesarCipher(String text, int shift) {
        StringBuilder result = new StringBuilder();
        for (char ch : text.toCharArray()) {
            if (ch >= 'A' && ch <= 'Z') {
                result.append((char)((ch - 'A' + shift) % 26 + 'A'));
            } else if (ch >= 'a' && ch <= 'z') {
                result.append((char)((ch - 'a' + shift) % 26 + 'a'));
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }

    // ASCII Table

    public static void displayASCIITable(int start, int end) {
        for (int i = start; i <= end; i++) {
            System.out.println(i + " -> " + (char) i);
        }
    }

    public static int[] stringToASCII(String text) {
        int[] asciiArr = new int[text.length()];
        for (int i = 0; i < text.length(); i++) {
            asciiArr[i] = (int) text.charAt(i);
        }
        return asciiArr;
    }

    public static String asciiToString(int[] asciiValues) {
        StringBuilder sb = new StringBuilder();
        for (int val : asciiValues) {
            sb.append((char) val);
        }
        return sb.toString();
    }

    // ASCII Art
    
    public static void asciiArt(char ch, int size) {
        for (int i = 1; i <= size; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
}