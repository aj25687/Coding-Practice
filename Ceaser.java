import java.util.Scanner;
public class Ceaser {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int numberOfTestCases = scan.nextInt();
        scan.nextLine();

        for(int i = 0; i<numberOfTestCases; i++){
            int shift = scan.nextInt();
            scan.nextLine();
            shift = ((shift % 26) + 26) % 26;
            String [] alphabet = new String[27];
            String [] shifted = new String[27];
            String alpha = " abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz";

            for(int j = 0; j<27; j++){
                alphabet[j] = alpha.substring(j, j+1);
                shifted[j] = alpha.substring(j+shift, j+1+shift);
            }
                String phrase = scan.nextLine();
                String newPhrase = "";
                    for(int l = 0; l<phrase.length(); l++){
                        String targetLetter = phrase.substring(l, l+1);
                        int targetIndex = 0;
                        for (int m = 0; m < 27; m++) {
                            if (shifted[m].equals(targetLetter)) { // Use .equals() for string comparison
                            targetIndex = m; // Return the index if found
                            break;
                            }
                        }
                        newPhrase += alphabet[targetIndex];
                    }
                    System.out.println(newPhrase);
                }            
                scan.close();
            }
        }
