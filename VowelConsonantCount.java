import java.util.Scanner;
public class VowelConsonantCount {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String str = sc.nextLine();

        int vowel=0, consonant=0;
        str= str.toLowerCase();
        for (int i= 0; i< str.length(); i++){
char ch = str.charAt(i);
//check if the character is a letter
           if (ch>='a' && ch<='z') {
                if (ch=='a' || ch=='e' || ch=='i' ||
                ch=='o'|| ch=='u'){
                    vowel++;
                }
                else {
                    consonant++;
                }
                
            }
        }
        System.out.println("String: " + str);
        System.out.println("Number of vowels: " + vowel);
        System.out.println("Number of consonants: " + consonant);
        sc.close();
    }
}