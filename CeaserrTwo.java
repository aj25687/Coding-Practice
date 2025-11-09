import java.util.Scanner;

public class CeaserrTwo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        // Read the number of test cases
        int numberOfTestCases = scan.nextInt();
        scan.nextLine(); // Consume the rest of the line

        for (int i = 0; i < numberOfTestCases; i++) {
            // 1. Read the shift key
            int shift = scan.nextInt();
            scan.nextLine(); // Consume the rest of the line
            
            // Normalize the shift (important for positive and negative shifts)
            // The problem uses a positive shift for ENCRYPTION.
            // Decrypting means we need to shift BACKWARD.
            // A shift of 's' for encryption means a shift of '26 - s' for decryption.
            shift = shift % 26; // Normalize to 0-25
            int decryptShift = (26 - shift) % 26; // Calculate the backward shift

            // 2. Read the encrypted phrase
            String phrase = scan.nextLine();
            StringBuilder decryptedPhrase = new StringBuilder();

            // 3. Decrypt character by character
            for (int l = 0; l < phrase.length(); l++) {
                char targetChar = phrase.charAt(l);

                if (targetChar >= 'a' && targetChar <= 'z') {
                    // For a letter, apply the decryption shift.
                    // 1. Subtract 'a' to get a 0-25 index (0 for 'a', 25 for 'z').
                    // 2. Add the decryption shift.
                    // 3. Apply modulo 26 to wrap around.
                    // 4. Add 'a' back to convert the index back to a character.
                    
                    char decryptedChar = (char) (((targetChar - 'a' + decryptShift) % 26) + 'a');
                    decryptedPhrase.append(decryptedChar);
                    
                } else if (targetChar == ' ') {
                    // Spaces remain unchanged (as per problem description)
                    decryptedPhrase.append(' ');
                } 
                // Any other character (punctuation, numbers, etc.) would also remain
                // unchanged, but the problem input only suggests lowercase letters and spaces.
            }
            
            System.out.println(decryptedPhrase.toString());
        }            
        scan.close();
    }
}