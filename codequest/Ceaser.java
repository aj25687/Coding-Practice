package codequest;
import java.util.Scanner;
public class Ceaser {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int numberOfTestCases = scan.nextInt();
        scan.nextLine(); // Consume the newline after the integer

        // Define the standard alphabet string (26 letters)
        String alphaBase = "abcdefghijklmnopqrstuvwxyz";

        for(int i = 0; i < numberOfTestCases; i++){
            int shift = scan.nextInt();
            scan.nextLine(); // Consume the newline after the integer

            // Normalize shift to 0-25
            shift = ((shift % 26) + 26) % 26;

            // Arrays will hold 26 characters (a-z)
            String [] alphabet = new String[26];
            String [] shifted = new String[26];
            
            // Build the arrays using only the 26 lowercase letters
            // 'alpha_base + alpha_base' ensures wrapping for the shifted array
            String wrapAlpha = alphaBase + alphaBase; 

            for(int j = 0; j < 26; j++){
                // alphabet[j] is the decrypted letter (a, b, c, ...)
                alphabet[j] = alphaBase.substring(j, j + 1); 
                
                // shifted[j] is the encrypted letter
                shifted[j] = wrapAlpha.substring(j + shift, j + 1 + shift);
            }
            
            String phrase = scan.nextLine();
            StringBuilder newPhrase = new StringBuilder(); // Use StringBuilder for efficiency

            for(int l = 0; l < phrase.length(); l++){
                String targetLetter = phrase.substring(l, l + 1);

                if (targetLetter.equals(" ")) {
                    // Spaces are not encrypted and remain unchanged
                    newPhrase.append(" "); 
                    continue; // Skip to the next character
                }

                // Look up the encrypted letter (targetLetter) in the 'shifted' array
                // The index 'm' will be the index of the corresponding decrypted letter
                int targetIndex = -1; 
                for (int m = 0; m < 26; m++) {
                    if (shifted[m].equals(targetLetter)) { 
                        targetIndex = m;
                        break; // Stop searching once found
                    }
                }
                
                // If a letter was found, append the decrypted letter from 'alphabet'
                if (targetIndex != -1) {
                    newPhrase.append(alphabet[targetIndex]);
                } else {
                    // Fallback for non-lowercase, non-space characters 
                    //(though not expected by the sample input, it's safer)
                    newPhrase.append(targetLetter);
                }
            }
            System.out.println(newPhrase.toString());
        }            
        scan.close();
    }
}
/* 
3
1
buubdl bu ebxo
3
ghvwurb wkh fdvwoh
6
yzkgr znk ynov*/
