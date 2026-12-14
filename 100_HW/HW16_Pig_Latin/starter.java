/*
   * Author: Justin Pyo
   * Date: 12/13/2026
   * Collaborator(s):
*/

import java.util.Scanner;  
class starter {
	public static void main(String args[]) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Please enter a sentence: ");
      String sentence = sc.nextLine();
      System.out.println("Here's your sentence in Pig Latin!");
      System.out.println(splitSentence(sentence));
	}
   
   public static String splitSentence(String s){
      String ans = "";
      while(s.indexOf(" ") != -1){
         int space = s.indexOf(" ");
         String word = s.substring(0, space);
         s = s.substring(space + 1);
         ans = ans + getPigWord(word) + " ";
      }
      ans = ans + getPigWord(s);


      return ans;

   }
   public static String getPigWord(String word){
      if(word.length() == 0) {
         return word;
      }

      boolean capital = word.substring(0,1).equals(word.substring(0,1).toUpperCase());

         if(word.length() >= 2 && (!"AEIOUaeiou".contains(word.substring(0,1))) && ("AEIOUaeiou".contains(word.substring(1,2)))){
            word = word.substring(1) + "-" + word.substring(0,1) + "ay";
         }
         else if(word.length() >= 2 && (!"AEIOUaeiou".contains(word.substring(0,1))) && (!"AEIOUaeiou".contains(word.substring(1,2)))){
            word = word.substring(2) + "-" + word.substring(0,2) + "ay";
         }
         else if(("AEIOUaeiou".contains(word.substring(0,1)))){
            word = word + "-" + "way";
         }
      
         if (capital == true) {
            word = word.substring(0,1).toUpperCase() + word.substring(1);
         }

         return word;
      
   }
}
