package codequest;
import java.util.Scanner;
public class Encryption {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        // Read the number of test cases
        int numberOfTestCases = scan.nextInt();
        scan.nextLine(); 
        
        for (int i = 0; i < numberOfTestCases; i++) {
            String type = scan.nextLine();
            String cipher = scan.nextLine();
            cipher += cipher.toUpperCase();
            String alpha = "abcdefghijklmnopqrstuvwxyz";
            alpha += alpha.toUpperCase();
            String [] cipherArray = new String[53];
            String [] alphabet = new String[53];
            
            for(int j = 0; j<52; j++){
                cipherArray[j] = cipher.substring(j, j+1); 
                alphabet[j] = alpha.substring(j, j+1);
            }
            cipherArray[52] = " "; 
            alphabet[52] = " ";
            int innerTestCase = scan.nextInt(); scan.nextLine();

            for(int k = 0; k < innerTestCase; k++){
                String phrase = scan.nextLine();
                String newPhrase = "";
                if(type.equals("ENCRYPT")){
                    for(int l = 0; l<phrase.length(); l++){
                        String targetLetter = phrase.substring(l, l+1);
                        int targetIndex = 0;
                        for (int m = 0; m < 53; m++) {
                            if (alphabet[m].equals(targetLetter)) { // Use .equals() for string comparison
                            targetIndex = m; // Return the index if found
                            }
                        }
                        newPhrase += cipherArray[targetIndex];
                    }
                    System.out.println(newPhrase);
                }
                if(type.equals("DECRYPT")){
                    for(int l = 0; l<phrase.length(); l++){
                        String targetLetter = phrase.substring(l, l+1);
                        int targetIndex = 0;
                        for (int m = 0; m < 53; m++) {
                            if (cipherArray[m].equals(targetLetter)) { // Use .equals() for string comparison
                            targetIndex = m; // Return the index if found
                            }
                        }
                        newPhrase += alphabet[targetIndex];
                    }
                    System.out.println(newPhrase);
                }
            }
        }
        scan.close();
    }
}



/*
 
2
ENCRYPT
aqswdefrgthyjukilopmnbvcxz
2
brady
qoawx
almostmaine
ayjkpmjagud
DECRYPT
aqswdefrgthyjukilopmnbvcxz
2
qoawx
ayjkpmjagud
  

total test case
encrypt/decrypt
key
inner test case
 */